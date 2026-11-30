<?php
$wsdl = "http://localhost:8142/?wsdl";
$error = null;

try {
    $client = new SoapClient($wsdl, ["trace" => true, "exceptions" => true]);

    $euro = isset($_POST['euro']) ? (float)$_POST['euro'] : 6500;
    $dh   = $client->conversionEuroToDh(["amount" => $euro])->return;

    $id  = isset($_GET['id']) ? (int)$_GET['id'] : 1;
    $acc = $client->getAccount(["id" => $id])->return ?? null;

    $res = $client->accountList()->return ?? [];
    $accounts = is_array($res) ? $res : [$res];
} catch (Exception $e) {
    $error = $e->getMessage();
}
?>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <title>Banque - Client SOAP PHP</title>
  <style>
    body { font-family: Arial, sans-serif; margin: 40px; }
    table { border-collapse: collapse; }
    td, th { border: 1px solid #999; padding: 6px 12px; }
    .err { color: #b00; }
  </style>
</head>
<body>
  <h1>Banque - Client SOAP PHP</h1>
  <?php if ($error): ?>
    <p class="err">Erreur : <?= htmlspecialchars($error) ?></p>
  <?php else: ?>
    <h2>Conversion Euro → DH</h2>
    <form method="post">
      <input type="number" step="any" name="euro" value="<?= $euro ?>"> EUR
      <button type="submit">Convertir</button>
    </form>
    <p><strong><?= $euro ?> EUR = <?= $dh ?> DH</strong></p>

    <h2>Consulter un compte</h2>
    <form method="get">
      ID : <input type="number" name="id" value="<?= $id ?>">
      <button type="submit">Consulter</button>
    </form>
    <?php if ($acc): ?>
      <p>Compte #<?= $acc->accountId ?> — solde : <?= $acc->balance ?> — créé le <?= $acc->createdAt ?></p>
    <?php else: ?>
      <p>Compte introuvable.</p>
    <?php endif; ?>

    <h2>Liste des comptes</h2>
    <table>
      <tr><th>ID</th><th>Solde</th><th>Créé le</th></tr>
      <?php foreach ($accounts as $a): ?>
        <tr><td><?= $a->accountId ?></td><td><?= $a->balance ?></td><td><?= $a->createdAt ?></td></tr>
      <?php endforeach; ?>
    </table>
  <?php endif; ?>
</body>
</html>
