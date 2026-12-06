package X;

/* JADX INFO: renamed from: X.N0b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC6053N0b implements NR7 {
    public final int A00;
    public final Integer A01;
    public final InterfaceC6707NSb A02;

    public AbstractC6053N0b(InterfaceC6707NSb interfaceC6707NSb, Integer num, int i) {
        this.A02 = interfaceC6707NSb;
        this.A00 = i;
        this.A01 = num;
    }

    public static InterfaceC6707NSb A00(AbstractC1735LCe abstractC1735LCe) {
        return ((N0N) abstractC1735LCe.A0D()).A00.A00;
    }

    public static C5164Mi3 A01(AbstractC1735LCe abstractC1735LCe) {
        return ((C6052N0a) abstractC1735LCe.A0D()).A00.A02.A03;
    }

    public InterfaceC6707NSb A02() {
        if (this instanceof M99) {
            return ((M99) this).A01;
        }
        if (this instanceof M95) {
            return ((M95) this).A00;
        }
        if (this instanceof M9A) {
            return ((M9A) this).A01;
        }
        if (this instanceof M9G) {
            return ((M9G) this).A00;
        }
        if (this instanceof M9C) {
            return ((M9C) this).A00;
        }
        if (this instanceof M98) {
            return ((M98) this).A00;
        }
        if (this instanceof M96) {
            return ((M96) this).A01;
        }
        if (this instanceof M9H) {
            return ((M9H) this).A03;
        }
        if (this instanceof M9E) {
            return ((M9E) this).A00;
        }
        if (this instanceof M9B) {
            return ((M9B) this).A00;
        }
        if (this instanceof M9D) {
            return ((M9D) this).A00;
        }
        if (this instanceof M97) {
            return ((M97) this).A00;
        }
        if (this instanceof M94) {
            return ((M94) this).A00;
        }
        if (this instanceof M9F) {
            return ((M9F) this).A00;
        }
        return this instanceof M93 ? ((M93) this).A00 : ((M92) this).A00;
    }

    public Integer A03() {
        if (this instanceof M99) {
            return 0Rv.A0Y;
        }
        if (this instanceof M95) {
            return 0Rv.A0F;
        }
        if (this instanceof M9A) {
            return 0Rv.A15;
        }
        if (this instanceof M9G) {
            return 0Rv.A0A;
        }
        if (this instanceof M9C) {
            return 0Rv.A09;
        }
        if (this instanceof M98) {
            return 0Rv.A1G;
        }
        if (this instanceof M96) {
            return 0Rv.A02;
        }
        if (this instanceof M9H) {
            return 0Rv.A07;
        }
        if (this instanceof M9E) {
            return 0Rv.A06;
        }
        if (this instanceof M9B) {
            return 0Rv.A0B;
        }
        if (this instanceof M9D) {
            return 0Rv.A0u;
        }
        if (this instanceof M97) {
            return 0Rv.A04;
        }
        if (this instanceof M94) {
            return ((M94) this).A01.A04;
        }
        if (this instanceof M9F) {
            return 0Rv.A0N;
        }
        return this instanceof M93 ? 0Rv.A0C : 0Rv.A01;
    }
}
