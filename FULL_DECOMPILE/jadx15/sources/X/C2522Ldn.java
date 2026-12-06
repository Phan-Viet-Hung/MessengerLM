package X;

import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;

/* JADX INFO: renamed from: X.Ldn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2522Ldn extends DataClassSuper {
    public static final C2522Ldn A02 = new C2522Ldn(EnumC4061MAg.CHECKING, false);
    public final EnumC4061MAg A00;
    public final boolean A01;

    public C2522Ldn(EnumC4061MAg enumC4061MAg, boolean z) {
        csz.A0n(enumC4061MAg);
        this.A00 = enumC4061MAg;
        this.A01 = z;
    }

    public final C2522Ldn A00() {
        return (this.A01 && this.A00 == EnumC4061MAg.CHECKING) ? new C2522Ldn(EnumC4061MAg.COMPLETE, true) : this;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2522Ldn) {
                C2522Ldn c2522Ldn = (C2522Ldn) obj;
                if (this.A00 != c2522Ldn.A00 || this.A01 != c2522Ldn.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 2n6.A02(this.A01, 18k.A07(this.A00));
    }

    public C2522Ldn() {
        this(EnumC4061MAg.CHECKING, false);
    }
}
