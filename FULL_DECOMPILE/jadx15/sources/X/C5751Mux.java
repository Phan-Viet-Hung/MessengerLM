package X;

import java.io.File;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Mux, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5751Mux implements cOb {
    public Function1 A00;
    public Function1 A01;
    public Function1 A02;

    public void ERx(bKG bkg) {
        this.A01.invoke(new CancellationException("Video trimming was cancelled"));
    }

    public void EUp(List list) {
        Function1 function1;
        Object objA0Q;
        csz.A0n(list);
        b9c b9cVar = (b9c) QJb.A0y(list);
        if (b9cVar == null) {
            function1 = this.A01;
            objA0Q = 001.A0Q("Empty results from video trimming");
        } else {
            function1 = this.A00;
            objA0Q = b9cVar.A0L;
        }
        function1.invoke(objA0Q);
    }

    public void Ech(bKG bkg, Throwable th) {
        csz.A0n(th);
        this.A01.invoke(th);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void Exz(double d) throws 0S4 {
        ((C6607NOe) this.A02).invoke(Double.valueOf(d));
    }

    public void F4Q(File file, long j) {
    }

    public void F4S(b9c b9cVar) {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void onStart() throws 0S4 {
        ((C6607NOe) this.A02).invoke(Double.valueOf(0.0d));
    }
}
