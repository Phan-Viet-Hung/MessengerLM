package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Kly, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0607Kly extends Vuw implements Function1 {
    public final int $t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0607Kly(JHM jhm, JGz jGz, ThreadKey threadKey, K63 k63, Long l, String str, int i, long j) {
        super(1);
        this.$t = i;
        this.A05 = k63;
        this.A01 = l;
        this.A04 = threadKey;
        this.A00 = j;
        this.A02 = jhm;
        this.A06 = str;
        this.A03 = jGz;
    }

    public static String A00(0dC r2, ThreadKey threadKey, Long l) {
        r2.A07("id", K63.A05(threadKey, l));
        return "id";
    }

    public static void A01(0dB r4, 0dC r5, 0dC r6, ThreadKey threadKey, C0607Kly c0607Kly) {
        K63 k63 = (K63) c0607Kly.A05;
        r4.A0C(K63.A03((JHM) c0607Kly.A02, (JGz) c0607Kly.A03, threadKey, k63, c0607Kly.A06), "data");
        r4.A0C(r5, "thread");
        r4.A0C(r6, "other_user");
    }

    public static void A02(0dC r2, String str, C0607Kly c0607Kly) {
        r2.A06(str, Long.valueOf(c0607Kly.A00));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        0dB r5 = (0dB) obj;
        switch (this.$t) {
            case 0:
                Hx3 hx3 = new Hx3();
                Long l = (Long) this.A01;
                ThreadKey threadKey = (ThreadKey) this.A04;
                String strA00 = A00(hx3, threadKey, l);
                Hx2 hx2 = new Hx2();
                A02(hx2, strA00, this);
                A01(r5, hx3, hx2, threadKey, this);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                Hx5 hx5 = new Hx5();
                Long l2 = (Long) this.A01;
                ThreadKey threadKey2 = (ThreadKey) this.A04;
                String strA01 = A00(hx5, threadKey2, l2);
                Hx4 hx4 = new Hx4();
                A02(hx4, strA01, this);
                A01(r5, hx5, hx4, threadKey2, this);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Hx7 hx7 = new Hx7();
                Long l3 = (Long) this.A01;
                ThreadKey threadKey3 = (ThreadKey) this.A04;
                String strA02 = A00(hx7, threadKey3, l3);
                Hx6 hx6 = new Hx6();
                A02(hx6, strA02, this);
                A01(r5, hx7, hx6, threadKey3, this);
                break;
            case 3:
                Hx9 hx9 = new Hx9();
                Long l4 = (Long) this.A01;
                ThreadKey threadKey4 = (ThreadKey) this.A04;
                String strA03 = A00(hx9, threadKey4, l4);
                Hx8 hx8 = new Hx8();
                A02(hx8, strA03, this);
                A01(r5, hx9, hx8, threadKey4, this);
                break;
            case 4:
                HxB hxB = new HxB();
                Long l5 = (Long) this.A01;
                ThreadKey threadKey5 = (ThreadKey) this.A04;
                String strA04 = A00(hxB, threadKey5, l5);
                HxA hxA = new HxA();
                A02(hxA, strA04, this);
                A01(r5, hxB, hxA, threadKey5, this);
                break;
            case 5:
                HxD hxD = new HxD();
                Long l6 = (Long) this.A01;
                ThreadKey threadKey6 = (ThreadKey) this.A04;
                String strA05 = A00(hxD, threadKey6, l6);
                HxC hxC = new HxC();
                A02(hxC, strA05, this);
                A01(r5, hxD, hxC, threadKey6, this);
                break;
            case 6:
                HxF hxF = new HxF();
                Long l7 = (Long) this.A01;
                ThreadKey threadKey7 = (ThreadKey) this.A04;
                String strA06 = A00(hxF, threadKey7, l7);
                HxE hxE = new HxE();
                A02(hxE, strA06, this);
                A01(r5, hxF, hxE, threadKey7, this);
                break;
            default:
                HxH hxH = new HxH();
                Long l8 = (Long) this.A01;
                ThreadKey threadKey8 = (ThreadKey) this.A04;
                String strA07 = A00(hxH, threadKey8, l8);
                HxG hxG = new HxG();
                A02(hxG, strA07, this);
                A01(r5, hxH, hxG, threadKey8, this);
                break;
        }
        return r5;
    }
}
