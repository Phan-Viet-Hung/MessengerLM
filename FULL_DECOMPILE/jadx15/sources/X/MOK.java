package X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MOK {
    public QuickPerformanceLogger A00;
    public InterfaceC6707NSb A01;
    public AtomicBoolean A02;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MOK) && csz.areEqual(this.A01, ((MOK) obj).A01));
    }

    public int hashCode() {
        return this.A01.hashCode();
    }

    public String toString() {
        return 18n.A0V("ResponseCardPerfLogger(userSession=", this.A01);
    }
}
