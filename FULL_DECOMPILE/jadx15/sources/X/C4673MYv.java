package X;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePrompt;

/* JADX INFO: renamed from: X.MYv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4673MYv {
    public Context A00;
    public InputMethodManager A01;
    public Fragment A02;
    public FbUserSession A03;
    public 5KX A04;
    public 19I A05;
    public MigColorScheme A06;
    public NotePrompt A07;
    public C5821Mw5 A08;
    public String A09;

    public static final void A00(Bundle bundle, C4673MYv c4673MYv) {
        IBinder windowToken;
        Fragment fragment = c4673MYv.A02;
        View view = fragment.mView;
        if (view == null || (windowToken = view.getWindowToken()) == null) {
            return;
        }
        c4673MYv.A01.hideSoftInputFromWindow(windowToken, 0);
        5KX r2 = c4673MYv.A04;
        if (r2.E4M()) {
            0YG parentFragmentManager = fragment.getParentFragmentManager();
            if (bundle == null) {
                bundle = 001.A06();
            }
            parentFragmentManager.A1T("PromptResponseCreationFragment", bundle);
            r2.FUk("PromptResponseCreationFragment");
        }
    }
}
