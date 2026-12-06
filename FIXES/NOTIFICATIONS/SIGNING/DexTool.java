import com.android.tools.smali.dexlib2.dexbacked.*;
import com.android.tools.smali.dexlib2.*;
import com.android.tools.smali.dexlib2.writer.builder.DexBuilder;
import com.android.tools.smali.dexlib2.writer.io.FileDataStore;
import brut.androlib.smali.SmaliBuilder;
import brut.androlib.smali.SmaliDecoder;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

public class DexTool {
    public static void main(String[] args) throws Exception {
        String mode = args[0];
        if (mode.equals("probe")) {
            byte[] b = Files.readAllBytes(Paths.get(args[1]));
            DexBackedDexFile df = new DexBackedDexFile(b, 0);
            System.out.println("api=" + df.opcodes.api + " classes=" + df.classCount + " strings=" + df.stringCount);
        } else if (mode.equals("dis")) {
            Path in = Paths.get(args[1]);
            Path out = Paths.get(args[2]);
            byte[] b = Files.readAllBytes(in);
            Path tmp = Files.createTempFile("dextool", ".zip");
            try (ZipOutputStream z = new ZipOutputStream(Files.newOutputStream(tmp))) {
                z.putNextEntry(new ZipEntry("classes.dex"));
                z.write(b);
                z.closeEntry();
            }
            DexBackedDexFile df = new DexBackedDexFile(b, 0);
            SmaliDecoder dec = new SmaliDecoder(tmp.toFile(), false);
            Files.createDirectories(out);
            dec.decodeFile(df, out.toFile());
            Files.deleteIfExists(tmp);
            System.out.println("disassembled " + in + " -> " + out);
        } else if (mode.equals("asm")) {
            int api = Integer.parseInt(args[3]);
            DexBuilder db = new DexBuilder(new Opcodes(api));
            SmaliBuilder sb = new SmaliBuilder(api);
            List<File> files = new ArrayList<>();
            try (java.util.stream.Stream<Path> s = Files.walk(Paths.get(args[1]))) {
                s.filter(p -> p.toString().endsWith(".smali")).forEach(p -> files.add(p.toFile()));
            }
            for (File f : files) {
                if (!sb.buildFile(f, db)) throw new RuntimeException("SmaliBuilder failed: " + f);
            }
            db.writeTo(new FileDataStore(new File(args[2])));
            System.out.println("assembled " + files.size() + " files -> " + args[2]);
        } else {
            throw new IllegalArgumentException("mode: probe|dis|asm");
        }
    }
}
