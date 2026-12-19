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
 int escurecer(int cor,float f){return Color.rgb((int)(Color.red(cor)*f),(int)(Color.green(cor)*f),(int)(Color.blue(cor)*f));}

 // Botão físico: degradê vertical, brilho no topo, borda fina, sombra colorida e estado pressionado afundado
 class BotaoDrawable extends android.graphics.drawable.Drawable{
  int topo,base,sombra,raio;boolean pressionado;
  BotaoDrawable(int topo,int base,int sombra,int raio){this.topo=topo;this.base=base;this.sombra=sombra;this.raio=raio;}
  public boolean isStateful(){return true;}
  protected boolean onStateChange(int[] estados){boolean p=false;for(int e:estados)if(e==android.R.attr.state_pressed)p=true;if(p!=pressionado){pressionado=p;invalidateSelf();return true;}return false;}
  public void draw(android.graphics.Canvas c){
   android.graphics.Rect b=getBounds();
   float margem=dp(2),reservaSombra=dp(9);
   float desloca=pressionado?dp(3):0;
   android.graphics.RectF r=new android.graphics.RectF(b.left+margem,b.top+margem+desloca,b.right-margem,b.bottom-reservaSombra+desloca);
   float rad=Math.min(dp(raio),r.height()/2f);
   android.graphics.Paint p=new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
   int t=pressionado?escurecer(topo,0.62f):topo;
   int bs=pressionado?escurecer(base,0.62f):base;
   p.setShader(new android.graphics.LinearGradient(0,r.top,0,r.bottom,t,bs,android.graphics.Shader.TileMode.CLAMP));
   p.setShadowLayer(pressionado?dp(3):dp(7),0,pressionado?dp(2):dp(5),sombra);
   c.drawRoundRect(r,rad,rad,p);
   p.setShadowLayer(0,0,0,0);p.setShader(null);
   // borda fina clara
   p.setStyle(android.graphics.Paint.Style.STROKE);p.setStrokeWidth(dp(1));p.setColor(Color.argb(46,255,255,255));
   android.graphics.RectF rb=new android.graphics.RectF(r.left+dp(1)/2f,r.top+dp(1)/2f,r.right-dp(1)/2f,r.bottom-dp(1)/2f);
   c.drawRoundRect(rb,rad,rad,p);
   // brilho na borda superior
   p.setColor(Color.argb(pressionado?40:110,255,255,255));p.setStrokeWidth(dp(1)+1);
   android.graphics.RectF rh=new android.graphics.RectF(r.left+rad*0.55f,r.top+dp(1),r.right-rad*0.55f,r.top+dp(1)+rad*1.4f);
   c.drawArc(rh,180,180,false,p);
   // sombra interna na parte de baixo
   p.setColor(Color.argb(70,0,0,0));
   android.graphics.RectF rs=new android.graphics.RectF(r.left+rad*0.55f,r.bottom-dp(1)-rad*1.4f,r.right-rad*0.55f,r.bottom-dp(1));
   c.drawArc(rs,0,180,false,p);
  }
  public void setAlpha(int a){}
  public void setColorFilter(android.graphics.ColorFilter f){}
  public int getOpacity(){return android.graphics.PixelFormat.TRANSLUCENT;}
 }
 // Pares de degradê por estilo (topo, base, sombra)
 int[] estilo(String cor){
  if(cor.equals("#b91c1c"))return new int[]{Color.parseColor("#F04438"),Color.parseColor("#B42318"),Color.argb(150,217,45,32)};
  if(cor.equals("#2563eb"))return new int[]{Color.parseColor("#4D84FF"),Color.parseColor("#2456D6"),Color.argb(160,47,107,255)};
  if(cor.equals("#3b2f63"))return new int[]{Color.parseColor("#4A3A7D"),Color.parseColor("#2E2450"),Color.argb(140,80,55,160)};
  if(cor.equals("#151c2e"))return new int[]{Color.parseColor("#1D2748"),Color.parseColor("#121831"),Color.argb(160,0,0,0)};
  return new int[]{Color.parseColor("#26315F"),Color.parseColor("#1A2145"),Color.argb(170,0,0,0)};
 }
 BotaoDrawable fundoBotao(String cor,int raio){int[] e=estilo(cor);return new BotaoDrawable(e[0],e[1],e[2],raio);}
 GradientDrawable fundo(String cor,int raio){GradientDrawable g=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{escurecer(Color.parseColor(cor),1.25f),Color.parseColor(cor)});g.setCornerRadius(dp(raio));g.setStroke(dp(1),Color.argb(40,255,255,255));return g;}

 // Logos dos botões dedicados, desenhados programaticamente
 class LogoDrawable extends android.graphics.drawable.Drawable{
  int tipo; // 0 Netflix, 1 prime video, 2 YouTube, 3 engrenagem
  LogoDrawable(int tipo){this.tipo=tipo;}
  public void draw(android.graphics.Canvas c){
   android.graphics.Rect b=getBounds();
   float cx=b.centerX(),cy=b.centerY()-dp(4);
   android.graphics.Paint p=new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
   p.setTextAlign(android.graphics.Paint.Align.CENTER);
   if(tipo==0){
    p.setColor(Color.parseColor("#E50914"));p.setTypeface(Typeface.create("sans-serif",Typeface.BOLD));
    p.setTextSize(dp(40));p.setTextScaleX(0.82f);
    p.setShadowLayer(dp(5),0,dp(2),Color.argb(140,229,9,20));
    android.graphics.Paint.FontMetrics fm=p.getFontMetrics();
    c.drawText("N",cx,cy-(fm.ascent+fm.descent)/2f,p);
   }else if(tipo==1){
    p.setColor(Color.WHITE);p.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));
    p.setTextSize(dp(19));
    c.drawText("prime video",cx,cy+dp(2),p);
    float largura=p.measureText("prime video");
    p.setStyle(android.graphics.Paint.Style.STROKE);p.setStrokeWidth(dp(3));p.setStrokeCap(android.graphics.Paint.Cap.ROUND);
    p.setColor(Color.parseColor("#00A8E1"));
    android.graphics.RectF arco=new android.graphics.RectF(cx-largura/2f,cy+dp(2),cx+largura/2f,cy+dp(20));
    c.drawArc(arco,25,130,false,p);
    // ponta da seta
    float ax=cx+largura/2f-dp(2),ay=cy+dp(11);
    android.graphics.Path seta=new android.graphics.Path();
    seta.moveTo(ax-dp(8),ay-dp(1));seta.lineTo(ax+dp(3),ay-dp(4));seta.lineTo(ax-dp(1),ay+dp(6));seta.close();
    p.setStyle(android.graphics.Paint.Style.FILL);c.drawPath(seta,p);
   }else if(tipo==2){
    p.setColor(Color.WHITE);p.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));
    p.setTextSize(dp(19));
    float larguraTexto=p.measureText("YouTube");
    float playL=dp(36),playA=dp(26),espaco=dp(8);
    float total=playL+espaco+larguraTexto;
    float x0=cx-total/2f;
    android.graphics.Paint pp=new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
    pp.setShader(new android.graphics.LinearGradient(0,cy-playA/2f,0,cy+playA/2f,Color.parseColor("#FF3B30"),Color.parseColor("#C40000"),android.graphics.Shader.TileMode.CLAMP));
    pp.setShadowLayer(dp(5),0,dp(3),Color.argb(130,255,0,0));
    c.drawRoundRect(new android.graphics.RectF(x0,cy-playA/2f,x0+playL,cy+playA/2f),dp(7),dp(7),pp);
    android.graphics.Path tri=new android.graphics.Path();
    tri.moveTo(x0+playL/2f-dp(4),cy-dp(6));tri.lineTo(x0+playL/2f-dp(4),cy+dp(6));tri.lineTo(x0+playL/2f+dp(7),cy);tri.close();
    pp.setShader(null);pp.setShadowLayer(0,0,0,0);pp.setColor(Color.WHITE);c.drawPath(tri,pp);
    p.setTextAlign(android.graphics.Paint.Align.LEFT);
    android.graphics.Paint.FontMetrics fm=p.getFontMetrics();
    c.drawText("YouTube",x0+playL+espaco,cy-(fm.ascent+fm.descent)/2f,p);
   }else{
    // engrenagem desenhada com caminho
    float rFora=dp(19),rDentro=dp(15),rFuro=dp(7);
    android.graphics.Path engrenagem=new android.graphics.Path();
    int dentes=8;
    for(int i=0;i<dentes;i++){
     double a0=(Math.PI*2/dentes)*i;
     double passo=Math.PI*2/dentes;
     double[] ang={a0,a0+passo*0.28,a0+passo*0.38,a0+passo*0.62,a0+passo*0.72};
     float[] raios={rDentro,rDentro,rFora,rFora,rDentro};
     for(int j=0;j<ang.length;j++){
      float x=cx+(float)(Math.cos(ang[j])*raios[j]);
      float y=cy+(float)(Math.sin(ang[j])*raios[j]);
      if(i==0&&j==0)engrenagem.moveTo(x,y);else engrenagem.lineTo(x,y);
     }
    }
    engrenagem.close();
    android.graphics.Path furo=new android.graphics.Path();
    furo.addCircle(cx,cy,rFuro,android.graphics.Path.Direction.CCW);
    engrenagem.addPath(furo);
    engrenagem.setFillType(android.graphics.Path.FillType.EVEN_ODD);
    p.setShader(new android.graphics.LinearGradient(0,cy-rFora,0,cy+rFora,Color.parseColor("#DCE7FF"),Color.parseColor("#8FB0FF"),android.graphics.Shader.TileMode.CLAMP));
    p.setShadowLayer(dp(4),0,dp(2),Color.argb(120,0,0,0));
    c.drawPath(engrenagem,p);
   }
  }
  public void setAlpha(int a){}
  public void setColorFilter(android.graphics.ColorFilter f){}
  public int getOpacity(){return android.graphics.PixelFormat.TRANSLUCENT;}
 }
 Button botaoLogoTV(String descricao,final int comando,int tipo,String corTopo,String corBase,int sombra){
  Button b=new Button(this);b.setText("");b.setContentDescription(descricao);
  android.graphics.drawable.LayerDrawable camadas=new android.graphics.drawable.LayerDrawable(new android.graphics.drawable.Drawable[]{
   new BotaoDrawable(Color.parseColor(corTopo),Color.parseColor(corBase),sombra,20),new LogoDrawable(tipo)});
  b.setBackground(camadas);b.setStateListAnimator(null);b.setElevation(0);
  LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,dp(68),1f);lp.setMargins(dp(5),dp(5),dp(5),dp(5));b.setLayoutParams(lp);
  b.setOnClickListener(new View.OnClickListener(){public void onClick(View v){
   v.animate().scaleX(0.94f).scaleY(0.94f).setDuration(70).withEndAction(new Runnable(){public void run(){v.animate().scaleX(1f).scaleY(1f).setDuration(120).start();}}).start();
   Vibrator vib=(Vibrator)getSystemService(Context.VIBRATOR_SERVICE);if(vib!=null)vib.vibrate(25);
   enviarRCA(descricao,comando);}});
  return b;}

 void apertar(View v){
  v.animate().scaleX(0.94f).scaleY(0.94f).setDuration(70).withEndAction(new Runnable(){public void run(){v.animate().scaleX(1f).scaleY(1f).setDuration(120).start();}}).start();
  Vibrator vib=(Vibrator)getSystemService(Context.VIBRATOR_SERVICE);if(vib!=null)vib.vibrate(25);}
 Button botao(String rotulo,final String pronto,String cor,int raio,int altura){
  Button b=new Button(this);b.setText(rotulo);b.setAllCaps(false);b.setTextColor(Color.WHITE);b.setTextSize(15);
  b.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));
  b.setBackground(fundoBotao(cor,raio));b.setStateListAnimator(null);b.setElevation(0);b.setPadding(0,0,0,dp(7));
  LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,dp(altura),1f);lp.setMargins(dp(5),dp(5),dp(5),dp(5));b.setLayoutParams(lp);
  b.setOnClickListener(new View.OnClickListener(){public void onClick(View v){apertar(v);enviar(rotulo,pronto);}});
  return b;}
 LinearLayout linha(){LinearLayout l=new LinearLayout(this);l.setOrientation(LinearLayout.HORIZONTAL);return l;}
 TextView secao(String texto){TextView t=new TextView(this);t.setText(texto);t.setTextColor(Color.parseColor("#7E8FC2"));t.setTextSize(11);t.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));t.setLetterSpacing(0.18f);t.setPadding(dp(8),dp(22),0,dp(6));return t;}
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
  b.setBackground(fundoBotao(cor,raio));b.setStateListAnimator(null);b.setElevation(0);b.setPadding(0,0,0,dp(7));
  LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,dp(altura),1f);lp.setMargins(dp(5),dp(5),dp(5),dp(5));b.setLayoutParams(lp);
  b.setOnClickListener(new View.OnClickListener(){public void onClick(View v){apertar(v);enviarRCA(rotulo,comando);}});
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
  b.setBackground(fundoBotao(cor,20));b.setStateListAnimator(null);b.setElevation(0);b.setPadding(0,0,0,dp(7));
  LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,dp(64),1f);lp.setMargins(dp(5),dp(5),dp(5),dp(5));b.setLayoutParams(lp);
  b.setOnClickListener(new View.OnClickListener(){public void onClick(View v){apertar(v);abrirAppRede(rotulo,caminho);}});
  return b;}
 ScrollView base(String marcaTxt,String titulo,String subTxt){
  ScrollView scroll=new ScrollView(this);
  GradientDrawable bg=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{Color.parseColor("#1B2653"),Color.parseColor("#0D1230"),Color.parseColor("#070A1C")});
  scroll.setBackground(bg);
  LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setPadding(dp(18),dp(30),dp(18),dp(36));
  scroll.addView(root);scroll.setTag(root);
  TextView marca=new TextView(this);marca.setText(marcaTxt);marca.setTextColor(Color.parseColor("#8FB0FF"));marca.setTextSize(11);marca.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));marca.setLetterSpacing(0.22f);marca.setGravity(Gravity.CENTER);root.addView(marca);
  TextView t=new TextView(this);t.setText(titulo);t.setTextColor(Color.WHITE);t.setTextSize(30);t.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));t.setGravity(Gravity.CENTER);t.setPadding(0,dp(4),0,0);root.addView(t);
  TextView sub=new TextView(this);sub.setText(subTxt);sub.setTextColor(Color.parseColor("#93A3CF"));sub.setTextSize(13);sub.setGravity(Gravity.CENTER);sub.setPadding(0,dp(2),0,0);root.addView(sub);
  status=new TextView(this);
  status.setText(ir!=null&&ir.hasIrEmitter()?"● Pronto":"Sem emissor infravermelho detectado");
  status.setTextColor(Color.parseColor("#4ADE80"));status.setTextSize(13);status.setGravity(Gravity.CENTER);
  GradientDrawable pilula=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{Color.argb(26,255,255,255),Color.argb(13,255,255,255)});
  pilula.setCornerRadius(dp(99));pilula.setStroke(dp(1),Color.argb(36,255,255,255));
  status.setBackground(pilula);status.setPadding(dp(18),dp(8),dp(18),dp(8));
  LinearLayout.LayoutParams slp=new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,LinearLayout.LayoutParams.WRAP_CONTENT);slp.gravity=Gravity.CENTER;slp.setMargins(0,dp(16),0,dp(10));status.setLayoutParams(slp);root.addView(status);
  return scroll;}
 void voltar(LinearLayout root){
  Button v=new Button(this);v.setText("‹  Meus controles");v.setAllCaps(false);v.setTextColor(Color.parseColor("#C7D4FF"));v.setTextSize(15);
  v.setBackground(fundoBotao("#1e293b",99));v.setStateListAnimator(null);v.setElevation(0);v.setPadding(dp(18),0,dp(18),dp(7));
  LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,dp(48));lp.setMargins(dp(5),dp(20),0,0);v.setLayoutParams(lp);
  v.setOnClickListener(new View.OnClickListener(){public void onClick(View x){telaInicial();}});
  root.addView(v);}
 void telaInicial(){
  ScrollView scroll=base("CONTROLES DO LUIZ","Meus controles","Escolha o aparelho");
  LinearLayout root=(LinearLayout)scroll.getTag();
  String[][] cards={{"📺","TV TCL 55P715","Android TV · infravermelho","tv","#3550B8","#22357F"},{"🔊","Som Samsung","MX-JS5000 · infravermelho","som","#7C4DFF","#4A2A9E"}};
  for(final String[] c:cards){
   LinearLayout card=new LinearLayout(this);card.setOrientation(LinearLayout.HORIZONTAL);card.setGravity(Gravity.CENTER_VERTICAL);
   card.setBackground(new BotaoDrawable(Color.parseColor("#232D5C"),Color.parseColor("#161D40"),Color.argb(170,0,0,0),22));
   card.setClickable(true);card.setFocusable(true);card.setPadding(dp(18),dp(16),dp(18),dp(24));
   LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT,LinearLayout.LayoutParams.WRAP_CONTENT);lp.setMargins(dp(5),dp(8),dp(5),dp(8));card.setLayoutParams(lp);
   TextView icone=new TextView(this);icone.setText(c[0]);icone.setTextSize(20);icone.setGravity(Gravity.CENTER);
   icone.setBackground(new BotaoDrawable(Color.parseColor(c[4]),Color.parseColor(c[5]),Color.argb(140,0,0,0),14));
   icone.setPadding(0,0,0,dp(6));
   LinearLayout.LayoutParams ilp=new LinearLayout.LayoutParams(dp(48),dp(52));ilp.setMargins(0,0,dp(16),0);icone.setLayoutParams(ilp);card.addView(icone);
   LinearLayout textos=new LinearLayout(this);textos.setOrientation(LinearLayout.VERTICAL);
   TextView nome=new TextView(this);nome.setText(c[1]);nome.setTextColor(Color.WHITE);nome.setTextSize(19);nome.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));textos.addView(nome);
   TextView desc=new TextView(this);desc.setText(c[2]);desc.setTextColor(Color.parseColor("#93A3CF"));desc.setTextSize(13);desc.setPadding(0,dp(4),0,0);textos.addView(desc);
   card.addView(textos);
   card.setOnClickListener(new View.OnClickListener(){public void onClick(View v){if(c[3].equals("tv"))telaTV();else telaSom();}});
   root.addView(card);}
  root.addView(secao("REDE LOCAL"));
  TextView dica=new TextView(this);dica.setText("IP do computador que abre aplicativos na TV pela rede. Se você baixou este aplicativo, troque pelo IP do seu computador.");dica.setTextColor(Color.parseColor("#93A3CF"));dica.setTextSize(13);dica.setPadding(dp(8),0,dp(8),dp(6));root.addView(dica);
  LinearLayout cfg=linha();
  final EditText campoIp=new EditText(this);campoIp.setText(ipServidor());campoIp.setTextColor(Color.WHITE);campoIp.setHint("192.168.1.10");campoIp.setHintTextColor(Color.parseColor("#5B6B96"));campoIp.setBackground(fundoBotao("#1e293b",20));campoIp.setPadding(dp(16),dp(12),dp(16),dp(18));
  LinearLayout.LayoutParams cip=new LinearLayout.LayoutParams(0,dp(60),2f);cip.setMargins(dp(5),dp(5),dp(5),dp(5));campoIp.setLayoutParams(cip);cfg.addView(campoIp);
  Button salvar=new Button(this);salvar.setText("Salvar");salvar.setAllCaps(false);salvar.setTextColor(Color.WHITE);salvar.setBackground(fundoBotao("#2563eb",20));salvar.setStateListAnimator(null);salvar.setElevation(0);salvar.setPadding(0,0,0,dp(7));
  LinearLayout.LayoutParams csp=new LinearLayout.LayoutParams(0,dp(60),1f);csp.setMargins(dp(5),dp(5),dp(5),dp(5));salvar.setLayoutParams(csp);
  salvar.setOnClickListener(new View.OnClickListener(){public void onClick(View v){String ip=campoIp.getText().toString().trim();if(ip.length()>0){getSharedPreferences("config",MODE_PRIVATE).edit().putString("ip_pc",ip).apply();status.setText("● IP salvo: "+ip);}}});
  cfg.addView(salvar);root.addView(cfg);
  TextView rodape=new TextView(this);rodape.setText("Versão 5.0 · Controles do Luiz");rodape.setTextColor(Color.parseColor("#5B6B96"));rodape.setTextSize(11);rodape.setGravity(Gravity.CENTER);rodape.setPadding(0,dp(26),0,0);root.addView(rodape);
  setContentView(scroll);}
 void telaTV(){
  ScrollView scroll=base("CONTROLES DO LUIZ","TV 55P715","Android TV · infravermelho");
  LinearLayout root=(LinearLayout)scroll.getTag();
  LinearLayout l1=linha();l1.addView(botaoTV("⏻  Ligar",0x54,"#b91c1c",22,66));root.addView(l1);
  LinearLayout l2=linha();
  l2.addView(botaoTV("Vol −",0x74,"#1e293b",20,66));
  l2.addView(botaoTV("Mudo",0xFC,"#1e293b",20,66));
  l2.addView(botaoTV("Vol +",0xF4,"#1e293b",20,66));
  root.addView(l2);
  root.addView(secao("APLICATIVOS"));
  LinearLayout a1=linha();
  a1.addView(botaoLogoTV("Netflix",0xF7,0,"#1A1A1A","#000000",Color.argb(170,0,0,0)));
  a1.addView(botaoLogoTV("prime video",0x83,1,"#123A63","#0A2440",Color.argb(160,10,60,110)));
  root.addView(a1);
  LinearLayout a2=linha();
  a2.addView(botaoLogoTV("YouTube",0x47,2,"#202020","#0D0D0D",Color.argb(170,0,0,0)));
  a2.addView(botaoLogoTV("Configurações",0xF3,3,"#26315F","#1A2145",Color.argb(170,0,0,0)));
  root.addView(a2);
  root.addView(secao("NAVEGAÇÃO"));
  LinearLayout n1=linha();n1.addView(botaoTV("Home",0x10,"#1e293b",20,62));n1.addView(botaoTV("▲",0x9A,"#1e293b",20,62));n1.addView(botaoTV("Fonte",0xC5,"#1e293b",20,62));root.addView(n1);
  LinearLayout n2=linha();n2.addView(botaoTV("◀",0x6A,"#1e293b",20,62));n2.addView(botaoTV("OK",0x2F,"#2563eb",20,66));n2.addView(botaoTV("▶",0xEA,"#1e293b",20,62));root.addView(n2);
  LinearLayout n3=linha();n3.addView(botaoTV("Voltar",0xE4,"#1e293b",20,62));n3.addView(botaoTV("▼",0x1A,"#1e293b",20,62));n3.addView(botaoTV("Sair",0x60,"#1e293b",20,62));root.addView(n3);
  root.addView(secao("CANAL E REPRODUÇÃO"));
  LinearLayout c1=linha();c1.addView(botaoTV("Canal −",0x34,"#1e293b",20,62));c1.addView(botaoTV("▶ ❚❚",0xA8,"#1e293b",20,62));c1.addView(botaoTV("Canal +",0xB4,"#1e293b",20,62));root.addView(c1);
  LinearLayout c2=linha();c2.addView(botaoTV("⏪",0xB8,"#1e293b",20,58));c2.addView(botaoTV("⏹",0xF8,"#1e293b",20,58));c2.addView(botaoTV("⏩",0x38,"#1e293b",20,58));root.addView(c2);
  root.addView(secao("MAIS FUNÇÕES"));
  LinearLayout m1=linha();m1.addView(botaoTV("Menu",0x10,"#151c2e",20,58));m1.addView(botaoTV("Info",0x3C,"#151c2e",20,58));root.addView(m1);
  LinearLayout m2=linha();m2.addView(botaoTV("Lista",0x78,"#151c2e",20,58));m2.addView(botaoTV("Guia",0x58,"#151c2e",20,58));root.addView(m2);
  voltar(root);
  setContentView(scroll);}
 void telaSom(){
  ScrollView scroll=base("CONTROLES DO LUIZ","MX-JS5000","Giga Sound · infravermelho");
  LinearLayout root=(LinearLayout)scroll.getTag();
  // Ligar + volume em destaque
  LinearLayout l1=linha();l1.addView(botao("⏻  Ligar",botoes[0][1],"#b91c1c",22,66));root.addView(l1);
  LinearLayout l2=linha();
  l2.addView(botao("Vol −",botoes[2][1],"#1e293b",20,66));
  l2.addView(botao("Mudo",botoes[3][1],"#1e293b",20,66));
  l2.addView(botao("Vol +",botoes[1][1],"#1e293b",20,66));
  root.addView(l2);
  root.addView(secao("FONTE"));
  int[] fontes={4,5,6,7,8,28};
  for(int i=0;i<fontes.length;i+=3){LinearLayout l=linha();for(int j=i;j<Math.min(i+3,fontes.length);j++)l.addView(botao(botoes[fontes[j]][0],botoes[fontes[j]][1],"#1e293b",20,62));root.addView(l);}
  root.addView(secao("REPRODUÇÃO"));
  LinearLayout lp1=linha();
  lp1.addView(botao("⏮",botoes[10][1],"#1e293b",99,66));
  lp1.addView(botao("▶  ❚❚",botoes[9][1],"#2563eb",99,66));
  lp1.addView(botao("⏭",botoes[11][1],"#1e293b",99,66));
  root.addView(lp1);
  LinearLayout lp2=linha();
  lp2.addView(botao("⏪",botoes[13][1],"#1e293b",99,58));
  lp2.addView(botao("⏹",botoes[14][1],"#1e293b",99,58));
  lp2.addView(botao("⏩",botoes[12][1],"#1e293b",99,58));
  root.addView(lp2);
  root.addView(secao("SOM E EFEITOS"));
  int[] efeitos={17,18,19,20,21};
  for(int i=0;i<efeitos.length;i+=3){LinearLayout l=linha();for(int j=i;j<Math.min(i+3,efeitos.length);j++)l.addView(botao(botoes[efeitos[j]][0],botoes[efeitos[j]][1],"#3b2f63",20,62));root.addView(l);}
  root.addView(secao("MAIS FUNÇÕES"));
  int[] mais={15,16,22,23,24,25,26,27};
  for(int i=0;i<mais.length;i+=2){LinearLayout l=linha();for(int j=i;j<Math.min(i+2,mais.length);j++)l.addView(botao(botoes[mais[j]][0],botoes[mais[j]][1],"#151c2e",20,58));root.addView(l);}
  TextView rodape=new TextView(this);rodape.setText("Versão 5.0 · Controles do Luiz");rodape.setTextColor(Color.parseColor("#5B6B96"));rodape.setTextSize(11);rodape.setGravity(Gravity.CENTER);rodape.setPadding(0,dp(26),0,0);root.addView(rodape);
  voltar(root);
  setContentView(scroll);
 }
 protected void onCreate(Bundle s){super.onCreate(s);ir=(ConsumerIrManager)getSystemService(Context.CONSUMER_IR_SERVICE);telaInicial();}
 public void onBackPressed(){telaInicial();}
}
