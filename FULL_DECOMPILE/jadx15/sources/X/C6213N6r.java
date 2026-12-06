package X;

import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.N6r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6213N6r implements NT9 {
    public fum A00 = NKW.A00;

    public C6213N6r() {
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // X.NT9
    public boolean DxH(AbstractC4347MLs abstractC4347MLs, CharSequence charSequence) {
        if (abstractC4347MLs instanceof C3981M7e) {
            String str = ((C3981M7e) abstractC4347MLs).A04;
            if (str.length() != 0 && QJX.A1K(charSequence, 0SF.A0o("{{", str, "}}"), false) && QJX.A1K(charSequence, 0SF.A0o("{{/", str, "}}"), false)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.NT9
    public void ECL(C4713MaP c4713MaP, AbstractC4347MLs abstractC4347MLs) {
        if (abstractC4347MLs instanceof C3981M7e) {
            this.A00.invoke(abstractC4347MLs, c4713MaP);
        }
    }
}
