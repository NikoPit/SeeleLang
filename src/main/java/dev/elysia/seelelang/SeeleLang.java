package dev.elysia.seelelang;

import dev.elysia.seelelang.ast.Parser;
import dev.elysia.seelelang.ast.NodeProgram;
import dev.elysia.seelelang.codegen.Generator;
import dev.elysia.seelelang.lexer.Lexer;
import dev.elysia.seelelang.lexer.Token;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class SeeleLang {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Incorrect usage. Use seelec <file.seele>");
            return;
        }

        if (!Utils.isLinux()) {
            System.out.println("Only Linux is supported rn");
            throw new RuntimeException("Only linux is supported");
        }

        String fileName = args[0];
        Path filePath = Path.of(fileName);
        String file;
        try {
            file = Files.readString(filePath);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        List<Token> tokens = new Lexer(file).tokenize();

        for (Token token : tokens) {
            System.out.println(token.getType());
            System.out.println(token.getValue());
        }

        Parser parser = new Parser(tokens);
        NodeProgram nodeProgram = parser.parse();

        String assembly = new Generator(nodeProgram).generate();
        System.out.println(assembly);

        makeBinary(assembly, "out");
    }

    public static void makeBinary(String assembly, String output) {
        try {
            File asmFile = new File(output + ".asm");
            asmFile.createNewFile();
            Files.write(Path.of(asmFile.getPath()), assembly.getBytes());

            // 汇编为对象文件
            Runtime.getRuntime().exec(new String[]{"nasm", "-f", "elf64", output + ".asm"});
            Runtime.getRuntime().exec(new String[]{"ld","-o",output,output + ".o"});

            Files.deleteIfExists(Path.of(asmFile.getPath()));
            Files.deleteIfExists(Path.of(asmFile.getPath() + ".o"));
        } catch (IOException e) {
            throw new RuntimeException("编译失败: " + e.getMessage(), e);
        }
    }
}
