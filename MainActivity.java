package br.inkpress.controle;
import android.app.Activity;import android.content.Context;import android.graphics.Color;import android.graphics.Typeface;import android.graphics.drawable.GradientDrawable;import android.os.Vibrator;import java.net.URL;import java.net.HttpURLConnection;import android.hardware.ConsumerIrManager;import android.os.Bundle;import android.view.Gravity;import android.view.View;import android.widget.*;
public class MainActivity extends Activity{
 ConsumerIrManager ir;TextView status;
 // Códigos Pronto do Samsung MX-JS5000 (protocolo Samsung 48 bits), base Harmony
 String[][] botoes={
  {"⏻ Ligar / Desligar","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Volume +","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Volume −","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 002C 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Mudo","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 002C 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Bluetooth","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"CD","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Rádio FM","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"AUX 1/2","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"USB 1/2","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"▶ Play / Pause","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"⏮ Anterior","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"⏭ Próxima","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"⏩ Avançar","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"⏪ Voltar","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"⏹ Parar","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 002C 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Repetir","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Ejetar CD","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Giga Sound","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Equalizador","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Football","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Beat Waving","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 002C 0010 002C 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"My Karaoke","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Display","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Sleep","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 002C 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Timer","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Auto Change","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 002C 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Apagar","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"Gravar USB","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"},
  {"TV Sound Connect","0000 006D 0034 0002 007D 0048 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 0011 0010 002C 0010 002C 0010 0011 0010 002C 0010 002C 0010 0011 0010 0011 0010 0011 0010 0011 0010 0656 007D 007F 0010 0656 007D 007F 0010 0656"}
 };
 void enviar(String rotulo,String pronto){
  if(ir==null||!ir.hasIrEmitter()){status.setText("Este celular não tem emissor infravermelho.");return;}
  String[] w=pronto.trim().split("\\s+");
  int div=Integer.parseInt(w[1],16);
  int intro=Integer.parseInt(w[2],16);
  double periodo=div*0.241246; // microssegundos por unidade Pronto
  int freq=(int)Math.round(1000000.0/periodo);
  int[] padrao=new int[intro*2];
  for(int i=0;i<intro*2;i++)padrao[i]=(int)Math.round(Integer.parseInt(w[4+i],16)*periodo);
  ir.transmit(freq,padrao);
  status.setText("● "+rotulo+" enviado");
 }
 int dp(int v){return (int)(v*getResources().getDisplayMetrics().density);}
 GradientDrawable fundo(String cor,int raio){GradientDrawable g=new GradientDrawable();g.setColor(Color.parseColor(cor));g.setCornerRadius(dp(raio));return g;}
 Button botao(String rotulo,final String pronto,String cor,int raio,int altura){
  Button b=new Button(this);b.setText(rotulo);b.setAllCaps(false);b.setTextColor(Color.WHITE);b.setTextSize(15);
  b.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));
  b.setBackground(fundo(cor,raio));b.setStateListAnimator(null);b.setElevation(dp(3));
  LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,dp(altura),1f);lp.setMargins(dp(5),dp(5),dp(5),dp(5));b.setLayoutParams(lp);
  b.setOnClickListener(new View.OnClickListener(){public void onClick(View v){
   v.animate().scaleX(0.94f).scaleY(0.94f).setDuration(70).withEndAction(new Runnable(){public void run(){v.animate().scaleX(1f).scaleY(1f).setDuration(120).start();}}).start();
   Vibrator vib=(Vibrator)getSystemService(Context.VIBRATOR_SERVICE);if(vib!=null)vib.vibrate(25);
   enviar(rotulo,pronto);}});
  return b;}
 LinearLayout linha(){LinearLayout l=new LinearLayout(this);l.setOrientation(LinearLayout.HORIZONTAL);return l;}
 TextView secao(String texto){TextView t=new TextView(this);t.setText(texto);t.setTextColor(Color.parseColor("#7d8aa5"));t.setTextSize(12);t.setLetterSpacing(0.18f);t.setPadding(dp(8),dp(22),0,dp(6));return t;}
 void enviarRCA(String rotulo,int comando){
  if(ir==null||!ir.hasIrEmitter()){status.setText("Sem emissor infravermelho");return;}
  int endereco=0x0F;
  int dados=(endereco&0xF)|(comando<<4)|((~endereco&0xF)<<12)|(((~comando)&0xFF)<<16);
  int[] padrao=new int[2+24*2+1];padrao[0]=4000;padrao[1]=4000;
  for(int i=0;i<24;i++){padrao[2+i*2]=500;padrao[3+i*2]=((dados>>i)&1)==1?2000:1000;}
  padrao[50]=500;
  ir.transmit(38000,padrao);
  status.setText("● "+rotulo+" enviado");}
 Button botaoTV(String rotulo,final int comando,String cor,int raio,int altura){
  Button b=new Button(this);b.setText(rotulo);b.setAllCaps(false);b.setTextColor(Color.WHITE);b.setTextSize(15);
  b.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));
  b.setBackground(fundo(cor,raio));b.setStateListAnimator(null);b.setElevation(dp(3));
  LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,dp(altura),1f);lp.setMargins(dp(5),dp(5),dp(5),dp(5));b.setLayoutParams(lp);
  b.setOnClickListener(new View.OnClickListener(){public void onClick(View v){
   v.animate().scaleX(0.94f).scaleY(0.94f).setDuration(70).withEndAction(new Runnable(){public void run(){v.animate().scaleX(1f).scaleY(1f).setDuration(120).start();}}).start();
   Vibrator vib=(Vibrator)getSystemService(Context.VIBRATOR_SERVICE);if(vib!=null)vib.vibrate(25);
   enviarRCA(rotulo,comando);}});
  return b;}
 String ipServidor(){return getSharedPreferences("config",MODE_PRIVATE).getString("ip_pc","192.168.1.10");}
 void abrirAppRede(final String rotulo,final String caminho){
  status.setText("● Abrindo "+rotulo+"...");
  new Thread(new Runnable(){public void run(){
   try{HttpURLConnection c=(HttpURLConnection)new URL("http://"+ipServidor()+":8765"+caminho).openConnection();c.setConnectTimeout(3000);c.setReadTimeout(3000);c.getResponseCode();c.disconnect();
    runOnUiThread(new Runnable(){public void run(){status.setText("● "+rotulo+" aberto na TV");}});
   }catch(final Exception e){runOnUiThread(new Runnable(){public void run(){status.setText("Não achei o PC na rede. Ele está ligado?");}});}
  }}).start();}
 Button botaoAppRede(String rotulo,final String caminho,String cor){
  Button b=new Button(this);b.setText(rotulo);b.setAllCaps(false);b.setTextColor(Color.WHITE);b.setTextSize(15);
  b.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));
  b.setBackground(fundo(cor,20));b.setStateListAnimator(null);b.setElevation(dp(3));
  LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,dp(64),1f);lp.setMargins(dp(5),dp(5),dp(5),dp(5));b.setLayoutParams(lp);
  b.setOnClickListener(new View.OnClickListener(){public void onClick(View v){
   v.animate().scaleX(0.94f).scaleY(0.94f).setDuration(70).withEndAction(new Runnable(){public void run(){v.animate().scaleX(1f).scaleY(1f).setDuration(120).start();}}).start();
   Vibrator vib=(Vibrator)getSystemService(Context.VIBRATOR_SERVICE);if(vib!=null)vib.vibrate(25);
   abrirAppRede(rotulo,caminho);}});
  return b;}
 ScrollView base(String marcaTxt,String titulo,String subTxt){
  ScrollView scroll=new ScrollView(this);
  GradientDrawable bg=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{Color.parseColor("#141a2e"),Color.parseColor("#07090f")});
  scroll.setBackground(bg);
  LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(dp(18),dp(28),dp(18),dp(36));
  scroll.addView(root);scroll.setTag(root);
  TextView marca=new TextView(this);marca.setText(marcaTxt);marca.setTextColor(Color.parseColor("#5b8cff"));marca.setTextSize(13);marca.setLetterSpacing(0.35f);marca.setGravity(Gravity.CENTER);root.addView(marca);
  TextView t=new TextView(this);t.setText(titulo);t.setTextColor(Color.WHITE);t.setTextSize(30);t.setTypeface(Typeface.create("sans-serif-light",Typeface.NORMAL));t.setGravity(Gravity.CENTER);root.addView(t);
  TextView sub=new TextView(this);sub.setText(subTxt);sub.setTextColor(Color.parseColor("#7d8aa5"));sub.setTextSize(13);sub.setGravity(Gravity.CENTER);root.addView(sub);
  status=new TextView(this);
  status.setText(ir!=null&&ir.hasIrEmitter()?"● Pronto — aponte o topo do celular para o aparelho":"Sem emissor infravermelho detectado");
  status.setTextColor(Color.parseColor("#4ade80"));status.setTextSize(13);status.setGravity(Gravity.CENTER);
  status.setBackground(fundo("#16203a",99));status.setPadding(dp(14),dp(8),dp(14),dp(8));
  LinearLayout.LayoutParams slp=new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,LinearLayout.LayoutParams.WRAP_CONTENT);slp.gravity=Gravity.CENTER;slp.setMargins(0,dp(16),0,dp(8));status.setLayoutParams(slp);root.addView(status);
  return scroll;}
 void voltar(LinearLayout root){
  Button v=new Button(this);v.setText("‹  Meus controles");v.setAllCaps(false);v.setTextColor(Color.parseColor("#93c5fd"));v.setTextSize(15);
  v.setBackground(fundo("#16203a",99));v.setStateListAnimator(null);
  LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,dp(44));lp.setMargins(dp(5),dp(18),0,0);v.setLayoutParams(lp);
  v.setOnClickListener(new View.OnClickListener(){public void onClick(View x){telaInicial();}});
  root.addView(v);}
 void telaInicial(){
  ScrollView scroll=base("CONTROLES DO LUIZ","Meus controles","Escolha o aparelho");
  LinearLayout root=(LinearLayout)scroll.getTag();
  String[][] cards={{"📺  TV TCL 55P715","Controle infravermelho da TV","tv"},{"🔊  Som Samsung MX-JS5000","Giga Sound · controle infravermelho","som"}};
  for(final String[] c:cards){
   LinearLayout card=new LinearLayout(this);card.setOrientation(LinearLayout.VERTICAL);card.setBackground(fundo("#1e293b",24));card.setElevation(dp(4));card.setPadding(dp(22),dp(22),dp(22),dp(22));
   LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,LinearLayout.LayoutParams.WRAP_CONTENT);lp.setMargins(dp(5),dp(8),dp(5),dp(8));card.setLayoutParams(lp);
   TextView nome=new TextView(this);nome.setText(c[0]);nome.setTextColor(Color.WHITE);nome.setTextSize(20);nome.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));card.addView(nome);
   TextView desc=new TextView(this);desc.setText(c[1]);desc.setTextColor(Color.parseColor("#7d8aa5"));desc.setTextSize(14);desc.setPadding(0,dp(6),0,0);card.addView(desc);
   card.setOnClickListener(new View.OnClickListener(){public void onClick(View v){if(c[2].equals("tv"))telaTV();else telaSom();}});
   root.addView(card);}
  root.addView(secao("REDE LOCAL (BOTÃO PLAY STORE)"));
  TextView dica=new TextView(this);dica.setText("IP do computador que abre aplicativos na TV pela rede. Se você baixou este aplicativo, troque pelo IP do seu computador.");dica.setTextColor(Color.parseColor("#7d8aa5"));dica.setTextSize(13);dica.setPadding(dp(8),0,dp(8),dp(6));root.addView(dica);
  LinearLayout cfg=linha();
  final EditText campoIp=new EditText(this);campoIp.setText(ipServidor());campoIp.setTextColor(Color.WHITE);campoIp.setHint("192.168.1.10");campoIp.setHintTextColor(Color.parseColor("#475569"));campoIp.setBackground(fundo("#1e293b",20));campoIp.setPadding(dp(16),dp(12),dp(16),dp(12));
  LinearLayout.LayoutParams cip=new LinearLayout.LayoutParams(0,dp(56),2f);cip.setMargins(dp(5),dp(5),dp(5),dp(5));campoIp.setLayoutParams(cip);cfg.addView(campoIp);
  Button salvar=new Button(this);salvar.setText("Salvar");salvar.setAllCaps(false);salvar.setTextColor(Color.WHITE);salvar.setBackground(fundo("#2563eb",20));salvar.setStateListAnimator(null);
  LinearLayout.LayoutParams csp=new LinearLayout.LayoutParams(0,dp(56),1f);csp.setMargins(dp(5),dp(5),dp(5),dp(5));salvar.setLayoutParams(csp);
  salvar.setOnClickListener(new View.OnClickListener(){public void onClick(View v){String ip=campoIp.getText().toString().trim();if(ip.length()>0){getSharedPreferences("config",MODE_PRIVATE).edit().putString("ip_pc",ip).apply();status.setText("● IP salvo: "+ip);}}});
  cfg.addView(salvar);root.addView(cfg);
  TextView rodape=new TextView(this);rodape.setText("Versão 4.5 · Controles do Luiz");rodape.setTextColor(Color.parseColor("#475569"));rodape.setTextSize(11);rodape.setGravity(Gravity.CENTER);rodape.setPadding(0,dp(26),0,0);root.addView(rodape);
  setContentView(scroll);}
 void telaTV(){
  ScrollView scroll=base("TCL","TV 55P715","Android TV · controle infravermelho");
  LinearLayout root=(LinearLayout)scroll.getTag();
  LinearLayout l1=linha();l1.addView(botaoTV("⏻  Ligar / Desligar",0x54,"#b91c1c",99,64));root.addView(l1);
  LinearLayout l2=linha();
  l2.addView(botaoTV("Volume −",0x74,"#1e293b",24,72));
  l2.addView(botaoTV("🔇 Mudo",0xFC,"#1e293b",24,72));
  l2.addView(botaoTV("Volume +",0xF4,"#1e293b",24,72));
  root.addView(l2);
  root.addView(secao("APLICATIVOS"));
  LinearLayout a1=linha();a1.addView(botaoTV("NETFLIX",0xF7,"#7f1d1d",20,64));a1.addView(botaoTV("prime video",0x83,"#0c4a6e",20,64));root.addView(a1);
  LinearLayout a2=linha();a2.addView(botaoTV("▶ YouTube",0x47,"#991b1b",20,64));a2.addView(botaoTV("⚙ Configurações",0xF3,"#334155",20,64));root.addView(a2);
  root.addView(secao("NAVEGAÇÃO"));
  LinearLayout n1=linha();n1.addView(botaoTV("⌂ Home",0x10,"#1e293b",20,60));n1.addView(botaoTV("▲",0x9A,"#1e293b",20,60));n1.addView(botaoTV("Fonte",0xC5,"#1e293b",20,60));root.addView(n1);
  LinearLayout n2=linha();n2.addView(botaoTV("◀",0x6A,"#1e293b",20,60));n2.addView(botaoTV("OK",0x2F,"#2563eb",20,60));n2.addView(botaoTV("▶",0xEA,"#1e293b",20,60));root.addView(n2);
  LinearLayout n3=linha();n3.addView(botaoTV("↩ Voltar",0xE4,"#1e293b",20,60));n3.addView(botaoTV("▼",0x1A,"#1e293b",20,60));n3.addView(botaoTV("Sair",0x60,"#1e293b",20,60));root.addView(n3);
  root.addView(secao("CANAL E REPRODUÇÃO"));
  LinearLayout c1=linha();c1.addView(botaoTV("Canal −",0x34,"#1e293b",20,60));c1.addView(botaoTV("▶ ❚❚",0xA8,"#1e293b",20,60));c1.addView(botaoTV("Canal +",0xB4,"#1e293b",20,60));root.addView(c1);
  LinearLayout c2=linha();c2.addView(botaoTV("⏪",0xB8,"#1e293b",20,56));c2.addView(botaoTV("⏹",0xF8,"#1e293b",20,56));c2.addView(botaoTV("⏩",0x38,"#1e293b",20,56));root.addView(c2);
  root.addView(secao("MAIS FUNÇÕES"));
  LinearLayout m1=linha();m1.addView(botaoTV("Menu",0x10,"#151c2e",20,56));m1.addView(botaoTV("Info",0x3C,"#151c2e",20,56));root.addView(m1);
  LinearLayout m2=linha();m2.addView(botaoTV("Lista",0x78,"#151c2e",20,56));m2.addView(botaoTV("Guia",0x58,"#151c2e",20,56));root.addView(m2);
  voltar(root);
  setContentView(scroll);}
 void telaSom(){
  ScrollView scroll=base("SAMSUNG","MX-JS5000","Giga Sound · controle infravermelho");
  LinearLayout root=(LinearLayout)scroll.getTag();
  // Ligar + volume em destaque
  LinearLayout l1=linha();l1.addView(botao("⏻  Ligar",botoes[0][1],"#b91c1c",99,64));root.addView(l1);
  LinearLayout l2=linha();
  l2.addView(botao("Volume −",botoes[2][1],"#1e293b",24,72));
  l2.addView(botao("🔇 Mudo",botoes[3][1],"#1e293b",24,72));
  l2.addView(botao("Volume +",botoes[1][1],"#1e293b",24,72));
  root.addView(l2);
  root.addView(secao("FONTE"));
  int[] fontes={4,5,6,7,8,28};
  for(int i=0;i<fontes.length;i+=3){LinearLayout l=linha();for(int j=i;j<Math.min(i+3,fontes.length);j++)l.addView(botao(botoes[fontes[j]][0],botoes[fontes[j]][1],"#1e293b",20,60));root.addView(l);}
  root.addView(secao("REPRODUÇÃO"));
  LinearLayout lp1=linha();
  lp1.addView(botao("⏮",botoes[10][1],"#1e293b",99,64));
  lp1.addView(botao("▶  ❚❚",botoes[9][1],"#2563eb",99,64));
  lp1.addView(botao("⏭",botoes[11][1],"#1e293b",99,64));
  root.addView(lp1);
  LinearLayout lp2=linha();
  lp2.addView(botao("⏪",botoes[13][1],"#1e293b",99,56));
  lp2.addView(botao("⏹",botoes[14][1],"#1e293b",99,56));
  lp2.addView(botao("⏩",botoes[12][1],"#1e293b",99,56));
  root.addView(lp2);
  root.addView(secao("SOM E EFEITOS"));
  int[] efeitos={17,18,19,20,21};
  for(int i=0;i<efeitos.length;i+=3){LinearLayout l=linha();for(int j=i;j<Math.min(i+3,efeitos.length);j++)l.addView(botao(botoes[efeitos[j]][0],botoes[efeitos[j]][1],"#3b2f63",20,60));root.addView(l);}
  root.addView(secao("MAIS FUNÇÕES"));
  int[] mais={15,16,22,23,24,25,26,27};
  for(int i=0;i<mais.length;i+=2){LinearLayout l=linha();for(int j=i;j<Math.min(i+2,mais.length);j++)l.addView(botao(botoes[mais[j]][0],botoes[mais[j]][1],"#151c2e",20,56));root.addView(l);}
  TextView rodape=new TextView(this);rodape.setText("Versão 4.5 · Controles do Luiz");rodape.setTextColor(Color.parseColor("#475569"));rodape.setTextSize(11);rodape.setGravity(Gravity.CENTER);rodape.setPadding(0,dp(26),0,0);root.addView(rodape);
  voltar(root);
  setContentView(scroll);
 }
 protected void onCreate(Bundle s){super.onCreate(s);ir=(ConsumerIrManager)getSystemService(Context.CONSUMER_IR_SERVICE);telaInicial();}
 public void onBackPressed(){telaInicial();}
}
