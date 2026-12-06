package X;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;
import com.facebook.presence.api.model.NotePromptResponse;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: X.MaY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4720MaY {
    public Context A00;
    public View A01;
    public InputMethodManager A02;
    public FrameLayout A03;
    public LinearLayout A04;
    public Fragment A05;
    public FbUserSession A06;
    public 5KX A07;
    public 19I A08;
    public 19I A09;
    public LithoView A0A;
    public MontageViewerReactionsOverlayView A0B;
    public NotePromptResponse A0C;
    public GDF A0D;
    public C5089Mgo A0E;
    public InterfaceC6737NTf A0F;
    public H8a A0G;
    public Ho9 A0H;
    public 0V3 A0I;
    public boolean A0J;

    /* JADX WARN: Code duplicated, block: B:23:0x0094  */
    public static final void A00(2bQ r25, C4720MaY c4720MaY, int i) {
        JSONObject jSONObjectA1B;
        long jA12;
        2lG r8;
        try {
            String str = c4720MaY.A0D.A06.A07;
            if (str == null) {
                str = "{}";
            }
            jSONObjectA1B = new JSONObject(str);
        } catch (JSONException e) {
            AbstractC1603L6w.A1H(AbstractC1602L6v.A0W(c4720MaY.A08), "note_prompt_conversion_extra_data_parse_failed", C1785LFc.__redex_internal_original_name, e);
            jSONObjectA1B = 001.A1B();
        }
        GDF gdf = c4720MaY.A0D;
        int i2 = gdf.A00;
        boolean z = gdf.A0B;
        String strOptString = jSONObjectA1B.optString("r");
        double dOptDouble = jSONObjectA1B.optDouble("rs", 0.0d);
        String strOptString2 = jSONObjectA1B.optString("rfv");
        ThreadKey threadKey = gdf.A05;
        if (threadKey == null) {
            jA12 = -1;
        } else {
            jA12 = threadKey.A19() ? threadKey.A01 : threadKey.A12();
        }
        2lF r13 = (2lF) 19I.A0F(c4720MaY.A09);
        FbUserSession fbUserSession = c4720MaY.A06;
        if (i == 13) {
            r8 = 2lG.A1o;
        } else if (i == 14) {
            r8 = 2lG.A1b;
        } else if (i == 17) {
            r8 = 2lG.A0y;
        } else if (i == 18) {
            r8 = 2lG.A1v;
        } else {
            r8 = 2lG.A1b;
        }
        2bL r9 = 2bL.A0O;
        NotePromptResponse notePromptResponse = c4720MaY.A0C;
        long j = notePromptResponse.A01;
        2lF.A04(r8, r9, 4bA.A03, r25, fbUserSession, r13, Long.valueOf(j), strOptString, strOptString2, (Set) null, dOptDouble, i2, jA12, AbstractC1603L6w.A08(notePromptResponse.A03), z, true, 001.A1W(gdf.A03, 8eU.A0G));
    }

    public final void A01() {
        H8a h8a = this.A0G;
        if (h8a == null) {
            csz.A0x("replyComposerController");
            throw 0S4.createAndThrow();
        }
        h8a.A01();
        Fv7.A19(this.A01, this.A02);
    }

    public final void A02() {
        this.A0J = false;
        C5089Mgo c5089Mgo = this.A0E;
        c5089Mgo.A02(c5089Mgo.A01, 16);
        LinearLayout linearLayout = this.A04;
        if (linearLayout != null) {
            linearLayout.setPadding(0, 0, 0, 0);
        }
        FrameLayout frameLayout = this.A03;
        if (frameLayout != null) {
            frameLayout.setVisibility(4);
        }
    }
}
