# Beyond The Stars (Minecraft Forge 1.20.1) — Alpha Scaffold

Base modular para o mod espacial **Beyond The Stars** (**Minecraft Java 1.20.1**, **Forge 47.3.22**).

## Como compilar o `.jar` SEM instalar Java ou Gradle no PC (GitHub Actions)
1. Crie um repositório gratuito no [GitHub](https://github.com/new) (ex.: `beyond-the-stars`).
2. Extraia este `.zip` no seu PC e envie **todo o conteúdo** (incluindo a pasta oculta `.github/`) para o repositório.
3. No GitHub, abra a aba **Actions**.
4. Clique no workflow **Build Beyond The Stars (Forge 1.20.1)** e aguarde finalizar (ou clique em **Run workflow**).
5. Ao terminar, baixe o artefato **`beyondthestars-1.20.1-forge-jar`**, extraia e coloque o `.jar` na pasta `mods` do Minecraft Forge 1.20.1.

## Como compilar localmente (opcional)
Requer **JDK 17** e **Gradle 8.x**:
```bash
gradle test        # Executa os testes unitários da simulação pura
gradle build       # Compila e gera o .jar em build/libs/
gradle runClient   # Abre o Minecraft Forge 1.20.1 de desenvolvimento
```

## O que foi incluído nesta atualização
- Workflow de build automático na nuvem: `.github/workflows/build.yml`
- Texturas PNG 16×16 para todos os 12 blocos e 2 itens (`pdd`, `oxygen_canister`)
- `blockstates/`, `models/block/` e `models/item/` em JSON
- `loot_tables/blocks/` para todos os 12 blocos (drop automático ao quebrar)
- Código-fonte modular Java (`space`, `physics`, `lifesupport`, `core`, `equipment`, `network`, `client/ui`) e testes JUnit 5

## Limitação conhecida
Os arquivos foram validados estaticamente (sintaxe JSON, estrutura PNG e balanceamento de chaves/parênteses em Java), mas o `.jar` ainda não foi compilado ou testado em tempo de execução dentro deste sandbox (que não possui `javac`, Gradle nem acesso externo).
