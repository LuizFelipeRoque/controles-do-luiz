# Controles do Luiz

Aplicativo Android de controle remoto por infravermelho, criado porque os aplicativos gratuitos de controle vêm cheios de anúncio e, muitas vezes, não têm o controle do aparelho que a gente precisa, principalmente rádios e televisões mais antigos.

A ideia é simples: uma tela inicial para escolher o aparelho e, dentro de cada controle, só os botões que importam, sem anúncio, sem cadastro e sem enrolação.

![Tela inicial](docs/tela-inicial.png)

## Controles incluídos

### TV TCL 55P715 (infravermelho)

![Controle da TV](docs/controle-tv.png)

- Ligar/desligar, volume e mudo
- Botões dedicados de Netflix, Prime Video, YouTube e Configurações, todos por infravermelho
- Navegação completa, Home, Fonte, Voltar, canal e reprodução

### Som Samsung MX-JS5000 (infravermelho)

![Controle do som](docs/controle-som.png)

- 29 botões: ligar, volume, mudo, Bluetooth, CD, FM, AUX, USB
- Reprodução, Giga Sound, equalizador, Football, Beat Waving, My Karaoke e mais
- Códigos no protocolo Samsung de 48 bits do controle original AH59-02694C

## Como funciona

- **Infravermelho:** usa o emissor infravermelho do celular (testado no Xiaomi 12 Lite). É só apontar o topo do celular para o aparelho.
- **Rede local:** o aplicativo também tem suporte a comandos pela rede de casa, para o que o infravermelho não alcança. Na tela inicial dá para trocar o IP do computador que faz essa ponte (campo "Rede local"); quem baixar deve colocar o IP do próprio computador.

## Baixar

O arquivo `controles-do-luiz.apk` neste repositório é o aplicativo pronto para instalar em celular Android com emissor infravermelho.

## Código

O código-fonte fica em `MainActivity.java`, em um único arquivo, sem bibliotecas externas. Os códigos infravermelhos de cada botão estão no próprio código, então dá para adaptar para outros aparelhos trocando os códigos.

## Licença

Uso livre para estudo e adaptação pessoal.
