package X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.communitynickname.SetCommunityNicknameDialogFragment;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KcD implements Runnable {
    public static final String __redex_internal_original_name = "SetCommunityNicknameDialogFragment$fetchNickname$1$onChanged$1";
    public final /* synthetic */ MutableLiveData A00;
    public final /* synthetic */ SetCommunityNicknameDialogFragment A01;
    public final /* synthetic */ KBi A02;
    public final /* synthetic */ String A03;

    public KcD(MutableLiveData mutableLiveData, SetCommunityNicknameDialogFragment setCommunityNicknameDialogFragment, KBi kBi, String str) {
        this.A01 = setCommunityNicknameDialogFragment;
        this.A03 = str;
        this.A00 = mutableLiveData;
        this.A02 = kBi;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // java.lang.Runnable
    public final void run() throws 0S4 {
        SetCommunityNicknameDialogFragment setCommunityNicknameDialogFragment = this.A01;
        String str = this.A03;
        setCommunityNicknameDialogFragment.A04 = str;
        String str2 = setCommunityNicknameDialogFragment.A05;
        if (str2 == null || str2.length() == 0) {
            SetCommunityNicknameDialogFragment.A06(setCommunityNicknameDialogFragment, str);
        }
        JUN jun = (JUN) 19I.A0F(setCommunityNicknameDialogFragment.A06);
        FbUserSession fbUserSession = setCommunityNicknameDialogFragment.A01;
        if (fbUserSession == null) {
            18k.A1I();
            throw 0S4.createAndThrow();
        }
        jun.A00(fbUserSession, setCommunityNicknameDialogFragment.A04, setCommunityNicknameDialogFragment.A05, 1, 1);
        this.A00.removeObserver(this.A02);
    }
}
