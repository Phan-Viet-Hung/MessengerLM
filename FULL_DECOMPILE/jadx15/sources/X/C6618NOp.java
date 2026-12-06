package X;

import app.hushmessenger.extension.TonePalette;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: X.NOp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6618NOp extends Vuw implements fum {
    public final int $t;
    public final String A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6618NOp(String str, int i) {
        super(2);
        this.$t = i;
        this.A00 = str;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                Throwable th = (Throwable) obj2;
                if (!001.A1V(obj)) {
                    0sS.A0I("PromoExtensionLogJSListener", 0SF.A0b("post_failed for ", this.A00), th);
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                List list = (List) obj;
                int iA1U = 18m.A1U(list, obj2);
                4LA r3 = new 4LA();
                String strA00 = QJC.A00(102);
                java.util.Map map = r3.A00;
                map.put(strA00, obj2);
                Object[] array = list.toArray(new String[iA1U]);
                String strA01 = 7Bq.A00(567);
                csz.A0o(array);
                map.put(strA01, array);
                String str = this.A00;
                if (str != null) {
                    map.put("entrypoint_key", str);
                }
                return r3.A00();
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                R8k r8k = (R8k) obj;
                Rko rko = (Rko) obj2;
                csz.A0n(r8k);
                csz.A0o(rko);
                String str2 = this.A00;
                csz.A0n(str2);
                return r8k.A00.A00(rko, str2);
            default:
                2Gk r0 = (2Gk) obj;
                long j = ((2Zc) obj2).A00;
                csz.A0q(r0, 0);
                MGV mgv = MGV.A1i;
                MGY mgy = MGY.A2p;
                String str3 = this.A00;
                20X r5 = 1Rt.A02;
                long jA01 = ((long) 2Zc.A01(j)) | 9221401712017801216L;
                C3489Ltt c3489Ltt = new C3489Ltt(null, null, 2H1.A0C(2H1.A0E(r5, jA01), ((long) 2Zc.A02(j)) | 9221401712017801216L), 1QN.A07, null, 1RT.A03, mgy, mgv, GqK.A00, str3, null, null, null, null, null, 3, 0, 0, false, false, false, false);
                1Nv r4 = new 1Nv();
                AbstractC1602L6v.A1J(c3489Ltt, r0.A0D, r4);
                1Rt r11 = Fv4.A0R(2H1.A0E(r5, jA01), r4.A00);
                C6603NOa c6603NOa = new C6603NOa(mgy, r4, mgv, str3, 3);
                long jA07 = ANS.A07();
                return AbstractC5327MmX.A07(r0, r11, c6603NOa, null, null, jA07, jA07, true, false, true, true);
        }
    }
}
