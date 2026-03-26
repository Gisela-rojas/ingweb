<?php
$a=5; $b=3;
echo "Multiplicación: ".($a*$b)."<br>";

$suma=0;
for($i=1;$i<=5;$i++){
  $suma+=$i*$i;
}
echo "Suma cuadrados: ".$suma."<br>";

$n=5; $fact=1;
for($i=1;$i<=$n;$i++){
  $fact*=$i;
}
echo "Factorial: ".$fact;
?>