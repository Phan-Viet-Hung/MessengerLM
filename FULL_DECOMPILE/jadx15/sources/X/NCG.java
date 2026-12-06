package X;

import java.util.Comparator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NCG implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        MLJ mlj = (MLJ) obj;
        MLJ mlj2 = (MLJ) obj2;
        csz.A0n(mlj);
        csz.A0o(mlj2);
        long j = mlj.A01;
        long j2 = mlj2.A01;
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }
}
