package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NI6 extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public final String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI6(Context context, 2Vu r3, String str, 5Bx r5) {
        super(2, r5);
        this.$t = 3;
        this.A06 = str;
        this.A02 = r3;
        this.A01 = context;
    }

    public final 5Bx create(Object obj, 5Bx r12) {
        Object obj2;
        Object obj3;
        String str;
        int i;
        switch (this.$t) {
            case 0:
                NI6 ni6 = new NI6(this.A05, this.A06, r12, 0);
                ni6.A01 = obj;
                return ni6;
            case TonePalette.NEUTRAL /* 1 */:
                return new NI6(this.A05, this.A06, r12, 1);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new NI6((MEmuDataRepository) this.A05, (C5120MhK) this.A02, this.A06, r12, (1G5) this.A03, (5Bi) this.A01);
            case 3:
                String str2 = this.A06;
                return new NI6((Context) this.A01, (2Vu) this.A02, str2, r12);
            case 4:
                obj2 = this.A05;
                obj3 = this.A01;
                str = this.A06;
                i = 4;
                break;
            default:
                obj2 = this.A05;
                str = this.A06;
                obj3 = this.A01;
                i = 5;
                break;
        }
        return new NI6(obj3, obj2, str, r12, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:121:0x0240 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x011f  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ba  */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01f5, code lost:
    
        if (r10 == r1) goto L108;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.NI6.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI6(MEmuDataRepository mEmuDataRepository, C5120MhK c5120MhK, String str, 5Bx r5, 1G5 r6, 5Bi r7) {
        super(2, r5);
        this.$t = 2;
        this.A05 = mEmuDataRepository;
        this.A06 = str;
        this.A02 = c5120MhK;
        this.A03 = r6;
        this.A01 = r7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI6(Object obj, String str, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        this.A05 = obj;
        this.A06 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI6(Object obj, Object obj2, String str, 5Bx r5, int i) {
        super(2, r5);
        this.$t = i;
        this.A05 = obj2;
        this.A06 = str;
        this.A01 = obj;
    }
}
