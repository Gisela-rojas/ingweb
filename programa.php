<?php
if($_POST){
  $a = $_POST['n1'];
  $b = $_POST['n2'];
  $n = $_POST['n3'];

  echo "Multiplicación: ".($a*$b)."<br>";

  $suma=0;
  for($i=1;$i<=5;$i++){
    $suma+=$i*$i;
  }
  echo "Suma cuadrados: ".$suma."<br>";

  $fact=1;
  for($i=1;$i<=$n;$i++){
    $fact*=$i;
  }
  echo "Factorial: ".$fact;
}
?>

<form method="post">
Número 1: <input name="n1"><br>
Número 2: <input name="n2"><br>
Número factorial: <input name="n3"><br>
<button type="submit">Calcular</button>
</form>