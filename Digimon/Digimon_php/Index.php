<?php
session_start();

$listas = require "lista_digimons.php";
$linhagem = require "linhagem.php";


// ================= API IMAGENS =================
function getDigimonImages() {
    $url = "https://digimon-api.vercel.app/api/digimon";

    $json = @file_get_contents($url);
    if (!$json) return [];

    $data = json_decode($json, true);

    $map = [];
    foreach ($data as $d) {
        $map[strtolower($d['name'])] = $d['img'];
    }

    return $map;
}

// CACHE DA API
if (!isset($_SESSION['imgs'])) {
    $_SESSION['imgs'] = getDigimonImages();
}

$imagens = $_SESSION['imgs'];


// ================= RESET =================
if (isset($_POST['reset'])) {
    $_SESSION = [];
}


// ================= ESTADO INICIAL =================
if (!isset($_SESSION['digimon'])) {
    $_SESSION['digimon'] = [
        "nome" => "Botamon",
        "nivel" => "Baby",
        "fase" => 1,
        "hp" => 0,
        "speed" => 0,
        "atk" => 0,
        "peso" => 0,
        "erros" => 0
    ];
}

$digimon = &$_SESSION['digimon'];


// ================= FASES =================
$fases = [
    1 => ["range"=>[1,5],"lista"=>"training"],
    2 => ["range"=>[5,10],"lista"=>"rookie"],
    3 => ["range"=>[10,20],"lista"=>"champion"],
    4 => ["range"=>[20,30],"lista"=>"ultimate"],
    5 => ["range"=>[30,50],"lista"=>"mega"]
];


// ================= FUNÇÕES =================
function limitar($v, $min, $max) {
    return max($min, min($max, (int)$v));
}

function distancia($d, $p) {
    return
        abs($d['hp'] - $p['hp']) * 2 +
        abs($d['peso'] - $p['peso']) * 2 +
        abs($d['speed'] - $p['speed']) +
        abs($d['atk'] - $p['atk']) +
        abs($d['erros'] - $p['erros']);
}


// ================= EVOLUÇÃO =================
if (isset($_POST['evoluir'])) {

    $fase = $digimon['fase'];
    $min = $fases[$fase]['range'][0];
    $max = $fases[$fase]['range'][1];

    $hp = limitar($_POST['hp'], $min, $max);
    $speed = limitar($_POST['speed'], $min, $max);
    $atk = limitar($_POST['atk'], $min, $max);
    $peso = limitar($_POST['peso'], $min, $max);
    $erroInput = limitar($_POST['erros'], 0, 3);

    // ACUMULA
    $digimon['hp'] += $hp;
    $digimon['speed'] += $speed;
    $digimon['atk'] += $atk;
    $digimon['peso'] += $peso;
    $digimon['erros'] += $erroInput;


    // ================= NUMEMON / SUKAMON =================
    if ($digimon['erros'] >= 10) {
        $digimon['nome'] = "Sukamon";
        $digimon['nivel'] = "Champion";
    } 
    elseif ($digimon['erros'] >= 5 && $digimon['fase'] >= 2) {
        $digimon['nome'] = "Numemon";
        $digimon['nivel'] = "Champion";
    } 
    else {

        // ================= LINHAGEM =================
        $nomeAtual = $digimon['nome'];

        if (isset($linhagem[$nomeAtual])) {

            $proximos = $linhagem[$nomeAtual];
            $lista = $listas[$fases[$fase]['lista']];

            $candidatos = [];

            foreach ($lista as $d) {
                if (in_array($d['nome'], $proximos)) {
                    $candidatos[] = $d;
                }
            }

            // evita sempre o mesmo
            shuffle($candidatos);

            $melhor = null;
            $menor = PHP_INT_MAX;

            foreach ($candidatos as $d) {

                $dist = distancia($d, $digimon);

                if ($dist < $menor) {
                    $menor = $dist;
                    $melhor = $d;
                }
            }

            if ($melhor) {
                $digimon['nome'] = $melhor['nome'];
                $digimon['nivel'] = $melhor['nivel'];
                $digimon['fase']++;
            }
        }
    }
}


// ================= IMAGEM =================
$nomeImg = strtolower($digimon['nome']);
$img = $imagens[$nomeImg] ?? "";


// ================= UI =================
$faseAtual = $digimon['fase'];
$min = $fases[$faseAtual]['range'][0] ?? 0;
$max = $fases[$faseAtual]['range'][1] ?? 0;
?>

<!DOCTYPE html>
<html>
<head>
    <title>Digimon</title>
    <style>
        body { background:#111; color:white; text-align:center; font-family:Arial; }
        .box { background:#222; padding:20px; margin:20px auto; width:320px; border-radius:10px; }
        input { margin:5px; padding:10px; width:200px; }
        button { padding:10px; background:orange; border:none; cursor:pointer; }
        img { margin-bottom:10px; }
    </style>
</head>
<body>

<h1>🐉 Digimon</h1>

<div class="box">

    <?php if ($img): ?>
        <img src="<?= $img ?>" width="150"><br>
    <?php else: ?>
        <p>Imagem não encontrada</p>
    <?php endif; ?>

    <p><b><?= $digimon['nome'] ?> (<?= $digimon['nivel'] ?>)</b></p>
    <p>Fase: <?= $digimon['fase'] ?></p>
    <p>HP: <?= $digimon['hp'] ?></p>
    <p>Speed: <?= $digimon['speed'] ?></p>
    <p>ATK: <?= $digimon['atk'] ?></p>
    <p>Peso: <?= $digimon['peso'] ?></p>
    <p>Erros: <?= $digimon['erros'] ?></p>
</div>

<div class="box">
    <p>Input permitido: <?= $min ?> até <?= $max ?></p>

    <form method="POST">
        <input type="number" name="hp" placeholder="HP" required>
        <input type="number" name="speed" placeholder="Speed" required>
        <input type="number" name="atk" placeholder="ATK" required>
        <input type="number" name="peso" placeholder="Peso" required>
        <input type="number" name="erros" placeholder="Erros">

        <br><br>
        <button name="evoluir">Evoluir</button>
    </form>
</div>

<div class="box">
    <form method="POST">
        <button name="reset">Resetar</button>
    </form>
</div>

</body>
</html>