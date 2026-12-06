package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Mz8 implements VjX {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public Mz8(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public void Edf(Throwable th) {
        if (this.$t != 0) {
            ((C5090Mgp) this.A01).A05.invoke(new L9B(this.A00, 2));
        } else {
            001.A07().post(new RunnableC6241N7u((Runnable) this.A00));
        }
    }

    public void onSuccess() {
        if (this.$t != 0) {
            ((C5090Mgp) this.A01).A04.invoke();
        } else {
            001.A07().post(new RunnableC6242N7v((Runnable) this.A01));
        }
    }
}
