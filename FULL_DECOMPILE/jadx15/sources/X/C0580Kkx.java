package X;

import app.hushmessenger.extension.TonePalette;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Kkx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0580Kkx extends Vuw implements Function0 {
    public final int $t;
    public final String A00;
    public final String A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0580Kkx(String str, String str2, String str3, int i) {
        super(0);
        this.$t = i;
        switch (i) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                this.A02 = str;
                this.A01 = str2;
                break;
            default:
                this.A01 = str;
                this.A02 = str2;
                break;
        }
        this.A00 = str3;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return 0SF.A1B("ENQUEUE start threadType=", this.A02, " trigger=", this.A01, " offlineId=", this.A00);
            case TonePalette.NEUTRAL /* 1 */:
                String str = this.A02;
                String str2 = this.A01;
                String str3 = this.A00;
                1nX r3 = 39B.A05();
                if (str != null && str.length() > 0) {
                    JFC jfc = JFC.A03;
                    JOD jod = new JOD();
                    jod.A00 = jfc;
                    jod.A01 = str;
                    jod.A02 = str3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r3.add(jod);
                }
                if (str2 != null && !QJX.A19(str2)) {
                    JFC jfc2 = JFC.A02;
                    JOD jod2 = new JOD();
                    jod2.A00 = jfc2;
                    jod2.A01 = str2;
                    jod2.A02 = null;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r3.add(jod2);
                }
                return 39B.A07(r3);
            default:
                List listAsList = Arrays.asList(this.A01, this.A02, this.A00);
                ArrayList arrayListA0z = 001.A0z();
                Iterator it = listAsList.iterator();
                while (it.hasNext()) {
                    7Bu.A1A(arrayListA0z, it);
                }
                return 39B.A01(", ", arrayListA0z);
        }
    }
}
