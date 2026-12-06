package X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;
import com.facebook.presence.status.viewer.viewmodel.StatusViewerViewModel;
import com.facebook.user.model.User;

/* JADX INFO: renamed from: X.NTj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public interface InterfaceC6741NTj {
    View Abs(Context context);

    LithoView AcB(Context context);

    void Adq(Context context);

    boolean CtR();

    void Ds6(FbUserSession fbUserSession, MontageBucketPreview montageBucketPreview, MigColorScheme migColorScheme, Note note, GDF gdf, C5326MmW c5326MmW, StatusViewerViewModel statusViewerViewModel, User user);

    void EYx();

    void F8c();

    void FGO(StatusViewerBottomSheetFragment statusViewerBottomSheetFragment);

    void onDismiss();
}
