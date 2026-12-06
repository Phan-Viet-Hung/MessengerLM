package X;

import android.content.Context;
import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.components.enhancedcreation.UgcEnhancedCreationPersonalityPillsLayoutManager;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mwl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5862Mwl implements 4Hf {
    public static final C5862Mwl A00 = new C5862Mwl();

    public /* bridge */ /* synthetic */ Object AAh(Context context) {
        csz.A0q(context, 0);
        float f = RecyclerView.A1E;
        C2462LcW c2462LcW = new C2462LcW(QJa.A00, 16, 16);
        UgcEnhancedCreationPersonalityPillsLayoutManager ugcEnhancedCreationPersonalityPillsLayoutManager = new UgcEnhancedCreationPersonalityPillsLayoutManager();
        ugcEnhancedCreationPersonalityPillsLayoutManager.A00 = context;
        ugcEnhancedCreationPersonalityPillsLayoutManager.A02 = c2462LcW;
        ugcEnhancedCreationPersonalityPillsLayoutManager.A01 = new SparseArray();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C1764LEa(context, ugcEnhancedCreationPersonalityPillsLayoutManager, 0);
    }
}
