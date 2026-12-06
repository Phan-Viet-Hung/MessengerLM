package X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: renamed from: X.MMo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4362MMo {
    public MigColorScheme A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4362MMo) && csz.areEqual(this.A00, ((C4362MMo) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return 18n.A0V("MdsHostThemeConfig(colorScheme=", this.A00);
    }
}
