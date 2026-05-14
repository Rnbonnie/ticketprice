{ pkgs ? import <nixpkgs> { config = { allowUnfree = true; }; } }:

pkgs.mkShell {
  name = "android-dev-env";

  buildInputs = with pkgs; [
    android-studio
    jdk17
    android-tools
  ];

  shellHook = ''
    # Устанавливаем JAVA_HOME на скачанный Nix'ом JDK
    export JAVA_HOME=${pkgs.jdk17}
    
    # Стандартный путь, куда Android Studio скачивает SDK
    export ANDROID_HOME=$HOME/Android/Sdk
    
    # Добавляем platform-tools (например, adb) в PATH
    export PATH=$ANDROID_HOME/platform-tools:$ANDROID_HOME/tools:$PATH

    echo "Окружение для разработки под Android загружено!"
    echo "Для запуска среды введи: android-studio"
  '';
}
