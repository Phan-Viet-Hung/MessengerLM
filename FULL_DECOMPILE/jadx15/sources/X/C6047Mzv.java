package X;

import com.facebook.primitive.textinput.TextInputView;

/* JADX INFO: renamed from: X.Mzv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6047Mzv implements NT0 {
    public 2Vu A00;
    public L9P A01;

    @Override // X.NT0
    public boolean AU9() {
        L9P l9p = this.A01;
        2aZ.A02((String) null);
        TextInputView textInputView = l9p.A02;
        if (textInputView != null) {
            return textInputView.isEnabled();
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.NT0
    public void Anc(AbstractC4257MIg abstractC4257MIg) throws 0Up {
        if (abstractC4257MIg instanceof C3892M3a) {
            this.A01.A05();
        } else {
            if (!(abstractC4257MIg instanceof M3Z)) {
                throw 18k.A1A();
            }
            this.A00.A02(((M3Z) abstractC4257MIg).A00 ? MC3.Text : MC3.Password);
        }
    }
}
