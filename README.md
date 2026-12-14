# GRAFIK MC — TextureEngine 0.3

Módulo Android/Kotlin para diagnosticar, em modo somente leitura, as preferências globais de seleção ANGLE do Android para:

- Free Fire: `com.dts.freefireth`
- Free Fire MAX: `com.dts.freefiremax`

## O que faz

- Verifica se o serviço Shizuku está conectado e se a permissão foi concedida.
- Lê `angle_gl_driver_selection_pkgs` e `angle_gl_driver_selection_values` pela API pública `Settings.Global`.
- Informa se os pacotes dos jogos estão instalados e qual preferência ANGLE aparece associada.
- Não escreve configurações, não injeta código, não modifica arquivos dos jogos e não interfere no anti-cheat.

## O que ainda não faz

Este diagnóstico não aplica o efeito massinha. ANGLE é uma camada de compatibilidade OpenGL ES sobre Vulkan; não é um filtro de textura. A leitura também não identifica ajustes proprietários do fabricante nem prova qual API gráfica o jogo está usando.

## Compilar

Requer JDK 17 e Android SDK 35:

```bash
gradle assembleDebug
```

O APK estará em `app/build/outputs/apk/debug/app-debug.apk`.

## Testar

1. Instale e inicie o Shizuku.
2. Instale o APK do GRAFIK MC.
3. Conceda a permissão Shizuku ao GRAFIK MC.
4. Toque em **ANALISAR COMPATIBILIDADE**.
5. Envie o relatório para comparar com o comportamento do Zayon.

## Próxima etapa

Comparar o relatório antes/depois de ativar o preset Leve no Zayon. Se as preferências ANGLE permanecerem iguais, isso é evidência de que o efeito não está sendo aplicado por essa configuração ANGLE específica — não identifica, por si só, o mecanismo alternativo.
