package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.SpannedString;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.compose.runtime.MutableState;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.homebase.onboarding.HomebaseChatEditorDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.quicksnap.consumption.archive.reactiondetail.MsgrQuicksnapReactionDetailBottomSheetFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.presence.status.viewer.FriendStatusViewerDelegate;
import com.facebook.presence.status.viewer.StatusViewerBottomSheetFragment;
import com.facebook.presence.status.viewer.viewmodel.StatusViewerViewModel;
import com.facebook.primitive.textinput.TextInputView;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.feature.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.google.common.collect.ImmutableList;
import com.meta.foa.widgets.AnimatableView;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import com.meta.metaai.shared.placedetails.MetaAIPlaceDetailsRepository;
import java.math.BigDecimal;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7H extends Vuw implements fum {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7H(Object obj, int i) {
        super(2);
        this.$t = i;
        this.A00 = obj;
    }

    public static C4838McU A00(CharSequence charSequence, Integer num, Object obj, String str, int i) {
        L7H l7h = new L7H(obj, i);
        return new C4838McU(null, MGY.A2b, MGY.A2U, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, charSequence, num, str, l7h, true);
    }

    public static Object A01(Object obj, Object obj2, L7H l7h) {
        csz.A0n(obj);
        csz.A0o(obj2);
        return l7h.A00;
    }

    public static L7H A02(Object obj, int i) {
        return new L7H(obj, i);
    }

    public static void A03(1RE r1, Object obj, Object[] objArr, int i) {
        r1.A02(new L7H(obj, i), objArr);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:413:0x0b24  */
    /* JADX WARN: Code duplicated, block: B:421:0x0b48  */
    /* JADX WARN: Code duplicated, block: B:423:0x0b54  */
    /* JADX WARN: Code duplicated, block: B:425:0x0b58  */
    /* JADX WARN: Code duplicated, block: B:428:0x0b5e  */
    /* JADX WARN: Code duplicated, block: B:432:0x0b68  */
    /* JADX WARN: Code duplicated, block: B:435:0x0b6e  */
    /* JADX WARN: Code duplicated, block: B:438:0x0b7e  */
    /* JADX WARN: Code duplicated, block: B:442:0x0b88  */
    /* JADX WARN: Code duplicated, block: B:447:0x0b92  */
    /* JADX WARN: Code duplicated, block: B:448:0x0b94  */
    /* JADX WARN: Code duplicated, block: B:453:0x0ba0  */
    /* JADX WARN: Code duplicated, block: B:457:0x0bb2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:460:0x0bb8  */
    /* JADX WARN: Code duplicated, block: B:465:0x0bc7  */
    /* JADX WARN: Code duplicated, block: B:467:0x0bcb  */
    /* JADX WARN: Code duplicated, block: B:472:0x0beb  */
    /* JADX WARN: Code duplicated, block: B:474:0x0bf8  */
    /* JADX WARN: Code duplicated, block: B:475:0x0bfa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:476:0x0bfc  */
    /* JADX WARN: Code duplicated, block: B:477:0x0c01  */
    /* JADX WARN: Code duplicated, block: B:478:0x0c04  */
    /* JADX WARN: Code duplicated, block: B:479:0x0c06  */
    /* JADX WARN: Code duplicated, block: B:47:0x0110  */
    /* JADX WARN: Code duplicated, block: B:482:0x0c10  */
    /* JADX WARN: Code duplicated, block: B:487:0x0c28  */
    /* JADX WARN: Code duplicated, block: B:488:0x0c2b  */
    /* JADX WARN: Code duplicated, block: B:489:0x0c2e  */
    /* JADX WARN: Code duplicated, block: B:490:0x0c32  */
    /* JADX WARN: Code duplicated, block: B:491:0x0c36  */
    /* JADX WARN: Code duplicated, block: B:492:0x0c39 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:493:0x0c3b  */
    /* JADX WARN: Code duplicated, block: B:496:0x0c41  */
    /* JADX WARN: Code duplicated, block: B:497:0x0c45  */
    /* JADX WARN: Code duplicated, block: B:498:0x0c47  */
    /* JADX WARN: Code duplicated, block: B:500:0x0c4b  */
    /* JADX WARN: Code duplicated, block: B:501:0x0c4f  */
    /* JADX WARN: Code duplicated, block: B:503:0x0c53  */
    /* JADX WARN: Code duplicated, block: B:504:0x0c57  */
    /* JADX WARN: Code duplicated, block: B:505:0x0c5b A[PHI: r27
      0x0c5b: PHI (r27v6 boolean) = (r27v4 boolean), (r27v7 boolean) binds: [B:424:0x0b56, B:422:0x0b52] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:507:0x0c68  */
    /* JADX WARN: Code duplicated, block: B:508:0x0c6c  */
    /* JADX WARN: Code duplicated, block: B:509:0x0c70  */
    /* JADX WARN: Code duplicated, block: B:511:0x0c74  */
    /* JADX WARN: Code duplicated, block: B:514:0x0c86  */
    /* JADX WARN: Code duplicated, block: B:517:0x0c9a  */
    /* JADX WARN: Code duplicated, block: B:521:0x0ca2 A[PHI: r1
      0x0ca2: PHI (r1v160 X.Mhf) = (r1v159 X.Mhf), (r1v162 X.Mhf) binds: [B:519:0x0c9e, B:409:0x0b10] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x011f A[Catch: Exception -> 0x019d, TRY_ENTER, TryCatch #0 {Exception -> 0x019d, blocks: (B:50:0x0118, B:53:0x011f, B:54:0x0126, B:55:0x0127, B:57:0x012d, B:59:0x0131, B:60:0x0138, B:61:0x0139, B:62:0x013c, B:64:0x0140, B:65:0x0147, B:66:0x0148, B:68:0x0159, B:69:0x0160, B:70:0x0161, B:72:0x0168, B:73:0x016f, B:74:0x0170, B:76:0x017c, B:77:0x0183, B:78:0x0184, B:80:0x0191, B:81:0x0198, B:82:0x0199), top: B:926:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:555:0x0ddb A[PHI: r0
      0x0ddb: PHI (r0v427 X.LCt) = (r0v405 X.LCt), (r0v408 X.LCt), (r0v419 X.LCt), (r0v430 X.LCt) binds: [B:554:0x0dd9, B:543:0x0d81, B:532:0x0d2e, B:530:0x0d18] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x0127 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:50:0x0118, B:53:0x011f, B:54:0x0126, B:55:0x0127, B:57:0x012d, B:59:0x0131, B:60:0x0138, B:61:0x0139, B:62:0x013c, B:64:0x0140, B:65:0x0147, B:66:0x0148, B:68:0x0159, B:69:0x0160, B:70:0x0161, B:72:0x0168, B:73:0x016f, B:74:0x0170, B:76:0x017c, B:77:0x0183, B:78:0x0184, B:80:0x0191, B:81:0x0198, B:82:0x0199), top: B:926:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x012d A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:50:0x0118, B:53:0x011f, B:54:0x0126, B:55:0x0127, B:57:0x012d, B:59:0x0131, B:60:0x0138, B:61:0x0139, B:62:0x013c, B:64:0x0140, B:65:0x0147, B:66:0x0148, B:68:0x0159, B:69:0x0160, B:70:0x0161, B:72:0x0168, B:73:0x016f, B:74:0x0170, B:76:0x017c, B:77:0x0183, B:78:0x0184, B:80:0x0191, B:81:0x0198, B:82:0x0199), top: B:926:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:582:0x0eb2  */
    /* JADX WARN: Code duplicated, block: B:59:0x0131 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:50:0x0118, B:53:0x011f, B:54:0x0126, B:55:0x0127, B:57:0x012d, B:59:0x0131, B:60:0x0138, B:61:0x0139, B:62:0x013c, B:64:0x0140, B:65:0x0147, B:66:0x0148, B:68:0x0159, B:69:0x0160, B:70:0x0161, B:72:0x0168, B:73:0x016f, B:74:0x0170, B:76:0x017c, B:77:0x0183, B:78:0x0184, B:80:0x0191, B:81:0x0198, B:82:0x0199), top: B:926:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0139 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:50:0x0118, B:53:0x011f, B:54:0x0126, B:55:0x0127, B:57:0x012d, B:59:0x0131, B:60:0x0138, B:61:0x0139, B:62:0x013c, B:64:0x0140, B:65:0x0147, B:66:0x0148, B:68:0x0159, B:69:0x0160, B:70:0x0161, B:72:0x0168, B:73:0x016f, B:74:0x0170, B:76:0x017c, B:77:0x0183, B:78:0x0184, B:80:0x0191, B:81:0x0198, B:82:0x0199), top: B:926:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0140 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:50:0x0118, B:53:0x011f, B:54:0x0126, B:55:0x0127, B:57:0x012d, B:59:0x0131, B:60:0x0138, B:61:0x0139, B:62:0x013c, B:64:0x0140, B:65:0x0147, B:66:0x0148, B:68:0x0159, B:69:0x0160, B:70:0x0161, B:72:0x0168, B:73:0x016f, B:74:0x0170, B:76:0x017c, B:77:0x0183, B:78:0x0184, B:80:0x0191, B:81:0x0198, B:82:0x0199), top: B:926:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0148 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:50:0x0118, B:53:0x011f, B:54:0x0126, B:55:0x0127, B:57:0x012d, B:59:0x0131, B:60:0x0138, B:61:0x0139, B:62:0x013c, B:64:0x0140, B:65:0x0147, B:66:0x0148, B:68:0x0159, B:69:0x0160, B:70:0x0161, B:72:0x0168, B:73:0x016f, B:74:0x0170, B:76:0x017c, B:77:0x0183, B:78:0x0184, B:80:0x0191, B:81:0x0198, B:82:0x0199), top: B:926:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0159 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:50:0x0118, B:53:0x011f, B:54:0x0126, B:55:0x0127, B:57:0x012d, B:59:0x0131, B:60:0x0138, B:61:0x0139, B:62:0x013c, B:64:0x0140, B:65:0x0147, B:66:0x0148, B:68:0x0159, B:69:0x0160, B:70:0x0161, B:72:0x0168, B:73:0x016f, B:74:0x0170, B:76:0x017c, B:77:0x0183, B:78:0x0184, B:80:0x0191, B:81:0x0198, B:82:0x0199), top: B:926:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:690:0x1436  */
    /* JADX WARN: Code duplicated, block: B:70:0x0161 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:50:0x0118, B:53:0x011f, B:54:0x0126, B:55:0x0127, B:57:0x012d, B:59:0x0131, B:60:0x0138, B:61:0x0139, B:62:0x013c, B:64:0x0140, B:65:0x0147, B:66:0x0148, B:68:0x0159, B:69:0x0160, B:70:0x0161, B:72:0x0168, B:73:0x016f, B:74:0x0170, B:76:0x017c, B:77:0x0183, B:78:0x0184, B:80:0x0191, B:81:0x0198, B:82:0x0199), top: B:926:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0168 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:50:0x0118, B:53:0x011f, B:54:0x0126, B:55:0x0127, B:57:0x012d, B:59:0x0131, B:60:0x0138, B:61:0x0139, B:62:0x013c, B:64:0x0140, B:65:0x0147, B:66:0x0148, B:68:0x0159, B:69:0x0160, B:70:0x0161, B:72:0x0168, B:73:0x016f, B:74:0x0170, B:76:0x017c, B:77:0x0183, B:78:0x0184, B:80:0x0191, B:81:0x0198, B:82:0x0199), top: B:926:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0170 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:50:0x0118, B:53:0x011f, B:54:0x0126, B:55:0x0127, B:57:0x012d, B:59:0x0131, B:60:0x0138, B:61:0x0139, B:62:0x013c, B:64:0x0140, B:65:0x0147, B:66:0x0148, B:68:0x0159, B:69:0x0160, B:70:0x0161, B:72:0x0168, B:73:0x016f, B:74:0x0170, B:76:0x017c, B:77:0x0183, B:78:0x0184, B:80:0x0191, B:81:0x0198, B:82:0x0199), top: B:926:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x017c A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:50:0x0118, B:53:0x011f, B:54:0x0126, B:55:0x0127, B:57:0x012d, B:59:0x0131, B:60:0x0138, B:61:0x0139, B:62:0x013c, B:64:0x0140, B:65:0x0147, B:66:0x0148, B:68:0x0159, B:69:0x0160, B:70:0x0161, B:72:0x0168, B:73:0x016f, B:74:0x0170, B:76:0x017c, B:77:0x0183, B:78:0x0184, B:80:0x0191, B:81:0x0198, B:82:0x0199), top: B:926:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:783:0x1a17  */
    /* JADX WARN: Code duplicated, block: B:786:0x1a41  */
    /* JADX WARN: Code duplicated, block: B:789:0x1a90  */
    /* JADX WARN: Code duplicated, block: B:78:0x0184 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:50:0x0118, B:53:0x011f, B:54:0x0126, B:55:0x0127, B:57:0x012d, B:59:0x0131, B:60:0x0138, B:61:0x0139, B:62:0x013c, B:64:0x0140, B:65:0x0147, B:66:0x0148, B:68:0x0159, B:69:0x0160, B:70:0x0161, B:72:0x0168, B:73:0x016f, B:74:0x0170, B:76:0x017c, B:77:0x0183, B:78:0x0184, B:80:0x0191, B:81:0x0198, B:82:0x0199), top: B:926:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0191 A[Catch: Exception -> 0x019d, TryCatch #0 {Exception -> 0x019d, blocks: (B:50:0x0118, B:53:0x011f, B:54:0x0126, B:55:0x0127, B:57:0x012d, B:59:0x0131, B:60:0x0138, B:61:0x0139, B:62:0x013c, B:64:0x0140, B:65:0x0147, B:66:0x0148, B:68:0x0159, B:69:0x0160, B:70:0x0161, B:72:0x0168, B:73:0x016f, B:74:0x0170, B:76:0x017c, B:77:0x0183, B:78:0x0184, B:80:0x0191, B:81:0x0198, B:82:0x0199), top: B:926:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0199 A[Catch: Exception -> 0x019d, TRY_LEAVE, TryCatch #0 {Exception -> 0x019d, blocks: (B:50:0x0118, B:53:0x011f, B:54:0x0126, B:55:0x0127, B:57:0x012d, B:59:0x0131, B:60:0x0138, B:61:0x0139, B:62:0x013c, B:64:0x0140, B:65:0x0147, B:66:0x0148, B:68:0x0159, B:69:0x0160, B:70:0x0161, B:72:0x0168, B:73:0x016f, B:74:0x0170, B:76:0x017c, B:77:0x0183, B:78:0x0184, B:80:0x0191, B:81:0x0198, B:82:0x0199), top: B:926:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:88:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:926:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:947:0x0bbe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:948:0x0c1c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:951:0x0c0a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v30, types: [X.M2U, android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v32, types: [X.M2U, android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v126, types: [boolean] */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws JSONException, 0S4, 0Up {
        OMl c3362Lrq;
        Function0 sl6;
        int i;
        int i2;
        TextInputView textInputView;
        1G5 r3;
        int i3;
        CharSequence charSequenceFilter;
        int iIntValue;
        4sd r1;
        4sd r2;
        long jA03;
        5y9 r4;
        int height;
        long jA0G;
        int iFzs;
        ArrayList arrayListA0z;
        boolean z;
        List list;
        int i4;
        int i5;
        long jA0G2;
        boolean z2;
        8fq r82;
        C2538LeM c2538LeM;
        Object obj3;
        02y r0;
        int i6;
        Object obj4;
        Object obj5;
        fum fumVar;
        C4015M8m c4015M8m;
        Object value;
        C1743LCt c1743LCtA0s;
        Object value2;
        Function0 function0;
        Object value3;
        Function1 function1;
        Object obj6;
        C5140Mhf c5140Mhf;
        ImagineGeneratedMedia imagineGeneratedMedia;
        ImagineError imagineError;
        String str;
        boolean z3;
        C1744LCw c1744LCw;
        C6558NMg c6558NMgA02;
        boolean z4;
        boolean z5;
        boolean z6;
        5Jf r5;
        NRX nrx;
        Integer num;
        NRX nrx2;
        List list2;
        5Jf r6;
        NRJ nrj;
        MCF mcf;
        boolean z7;
        Yoq yoq;
        Object value4;
        C5317MmK c5317MmK;
        List list3;
        Iterator it;
        C4429MPe c4429MPe;
        boolean z8;
        C4429MPe c4429MPe2;
        ImagineGeneratedMedia imagineGeneratedMedia2;
        String str2;
        EnumC4208MGa enumC4208MGa;
        boolean z9;
        MCF mcf2;
        ImagineGeneratedMedia imagineGeneratedMedia3;
        ImagineGeneratedMedia imagineGeneratedMedia4;
        AbstractC4271MIu abstractC4271MIu;
        Function1 function2;
        C5127MhR c5127MhR;
        ImagineGeneratedMedia imagineGeneratedMedia5;
        C5127MhR c5127MhR2;
        ImagineGeneratedMedia imagineGeneratedMedia6;
        String str3;
        FeedbackMedia feedbackMedia;
        Object value5;
        C4808Mc0 c4808Mc0;
        Object value6;
        Object value7;
        String str4;
        Object next;
        boolean zBooleanValue;
        Boolean bool;
        Integer num2;
        int iOrdinal;
        Object obj7;
        String str5;
        String str6;
        String str7;
        Bundle bundle;
        String string;
        Uri uriA04;
        MediaPlayer mediaPlayer;
        MediaPlayer mediaPlayer2;
        MediaPlayer mediaPlayer3;
        MediaPlayer mediaPlayer4;
        MediaPlayer mediaPlayer5;
        MediaPlayer mediaPlayer6;
        MediaPlayer mediaPlayer7;
        MMj mMj;
        Object obj8;
        Object value8;
        M4Q m4q;
        Object obj9 = obj2;
        switch (this.$t) {
            case 0:
                SwitchCompat switchCompat = (SwitchCompat) obj9;
                boolean zA1S = 18m.A1S(obj, switchCompat);
                C2415Lbc c2415Lbc = (C2415Lbc) this.A00;
                int i7 = c2415Lbc.A02;
                int i8 = c2415Lbc.A03;
                int i9 = c2415Lbc.A00;
                int i10 = c2415Lbc.A01;
                int[][] iArr = LCT.A01;
                switchCompat.A0C = AbstractC1602L6v.A0L(iArr, i7, i8);
                switchCompat.A0M = zA1S;
                SwitchCompat.A04(switchCompat);
                switchCompat.A0B = AbstractC1602L6v.A0L(iArr, i9, i10);
                switchCompat.A0L = zA1S;
                SwitchCompat.A03(switchCompat);
                i6 = 82;
                obj4 = switchCompat;
                sl6 = C6557NMf.A02(obj4, i6);
                return new 2bA(sl6);
            case TonePalette.NEUTRAL /* 1 */:
                View view = (View) obj;
                boolean zA1V = 001.A1V(obj9);
                csz.A0n(view);
                MXS mxs = new MXS();
                mxs.A00 = view;
                mxs.A01 = zA1V;
                ANR.A1M(this.A00, mxs);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                LCT lct = (LCT) obj9;
                Function1 function3 = ((C3663Lwj) A01(obj, lct, this)).A03;
                lct.A00 = function3 != null ? A02(function3, 1) : null;
                i6 = 83;
                obj4 = lct;
                sl6 = C6557NMf.A02(obj4, i6);
                return new 2bA(sl6);
            case 3:
                SwitchCompat switchCompat2 = (LCT) obj9;
                switchCompat2.setEnabled(((C3663Lwj) A01(obj, switchCompat2, this)).A06);
                switchCompat2.setOnCheckedChangeListener(switchCompat2);
                if (!switchCompat2.isEnabled()) {
                    switchCompat2.setAlpha(0.4f);
                }
                i6 = 84;
                obj4 = switchCompat2;
                sl6 = C6557NMf.A02(obj4, i6);
                return new 2bA(sl6);
            case 4:
                d2h d2hVar = (d2h) obj9;
                d2hVar.A05 = ((C3689Lx9) A01(obj, d2hVar, this)).A00;
                sl6 = C6566NMo.A07(70);
                return new 2bA(sl6);
            case 5:
                SwitchCompat switchCompat3 = (LAA) obj9;
                boolean zA1S2 = 18m.A1S(obj, switchCompat3);
                C3687Lx7 c3687Lx7 = (C3687Lx7) this.A00;
                int i11 = (c3687Lx7.A05 ? 1 : 0) | (c3687Lx7.A06 ? 2 : 0) | (c3687Lx7.A03 ? 4 : 0) | (c3687Lx7.A04 ? 8 : 0);
                if ((switchCompat3.A01 & i11) == 0) {
                    switchCompat3.A01 = i11;
                    switchCompat3.A02 = zA1S2;
                    switchCompat3.invalidateSelf();
                }
                i6 = 118;
                obj4 = switchCompat3;
                sl6 = C6557NMf.A02(obj4, i6);
                return new 2bA(sl6);
            case 6:
                SwitchCompat switchCompat4 = (RecyclerView) obj9;
                boolean zA1Q = 18m.A1Q(obj, switchCompat4);
                C3641LwN c3641LwN = (C3641LwN) this.A00;
                switchCompat4.A1A(new LE4(c3641LwN.A00, AbstractC4480MRf.A00(20V.A03, false), c3641LwN.A02, zA1Q));
                ((C1764LEa) switchCompat4).A1S(c3641LwN.A01.A00);
                i6 = 139;
                obj4 = switchCompat4;
                sl6 = C6557NMf.A02(obj4, i6);
                return new 2bA(sl6);
            case 7:
                SwitchCompat switchCompat5 = (RecyclerView) obj9;
                boolean zA1Q2 = 18m.A1Q(obj, switchCompat5);
                C3649LwV c3649LwV = (C3649LwV) this.A00;
                switchCompat5.A1A(new LE4(c3649LwV.A01, AbstractC4480MRf.A00(20V.A03, zA1Q2), c3649LwV.A03, false));
                ((C1764LEa) switchCompat5).A1S(c3649LwV.A02.A00);
                i6 = 143;
                obj4 = switchCompat5;
                sl6 = C6557NMf.A02(obj4, i6);
                return new 2bA(sl6);
            case 8:
                SwitchCompat switchCompat6 = (RecyclerView) obj9;
                boolean zA1Q3 = 18m.A1Q(obj, switchCompat6);
                C3642LwO c3642LwO = (C3642LwO) this.A00;
                switchCompat6.A1A(new LE4(c3642LwO.A00, new C4677MYz(null, 2QF.A0D, 20V.A0A, null, null, null, null, 1.0f, 2132410399, 0, 2132410395, 0, false), c3642LwO.A02, zA1Q3));
                ((C1764LEa) switchCompat6).A1S(c3642LwO.A01.A00);
                i6 = 144;
                obj4 = switchCompat6;
                sl6 = C6557NMf.A02(obj4, i6);
                return new 2bA(sl6);
            case 9:
                C6608NOf.A02((2Vu) this.A00, 28);
                return 001.A0L();
            case 10:
                2Gk r7 = (2Gk) obj;
                long j = ((2Zc) obj9).A00;
                csz.A0q(r7, 0);
                r7.A08(-2126857741);
                try {
                    C2991Llr c2991Llr = (C2991Llr) this.A00;
                    C2511LdM c2511LdM = (C2511LdM) 4a9.A01(r7, c2991Llr.A01.A0D);
                    r7.A07();
                    5W3 r8 = 5W3.A01(c2991Llr.A02);
                    r7.A08(-2126857740);
                    GradientDrawable gradientDrawable = (GradientDrawable) 2Gp.A00(r7, C6557NMf.A02(r8, 169), new Object[0]);
                    r7.A07();
                    r7.A08(-2126857739);
                    int iA03 = Fv8.A03(r7, new C6515NKp(r7, j, 0), new Object[]{Integer.valueOf(2Zc.A01(j))});
                    r7.A08(-2126857738);
                    1Rt r9 = (1Rt) NMB.A00(r7, new Object[]{Integer.valueOf(iA03)}, iA03, 4);
                    r7.A07();
                    r7.A08(-2126857737);
                    C4026M8x c4026M8x = (C4026M8x) C6566NMo.A05(r7, new Object[]{Unit.INSTANCE}, 117);
                    r7.A07();
                    r7.A08(-2126857736);
                    int iA04 = Fv8.A03(r7, new C6515NKp(c2991Llr, j, 1), new Object[]{new 2Zc(j)});
                    NQU nqu = c2511LdM.A02;
                    if ((nqu instanceof C5754Mv0) || (nqu instanceof bfb) || (nqu instanceof FAQ)) {
                        c2991Llr.A03.invoke();
                        MigColorScheme migColorScheme = c2991Llr.A02;
                        NIU niuA14 = AbstractC1600L6t.A14(c2991Llr.A01, 12);
                        18m.A0r(1, r9, migColorScheme, gradientDrawable);
                        C3343LrX c3343LrX = new C3343LrX();
                        c3343LrX.A01 = r9;
                        c3343LrX.A02 = migColorScheme;
                        c3343LrX.A00 = gradientDrawable;
                        c3343LrX.A04 = nqu instanceof bfb;
                        c3343LrX.A03 = niuA14;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c3343LrX;
                    }
                    20X r10 = 1Rt.A02;
                    1Rt r20 = Fv5.A0Q(r10, 100.0f);
                    ArrayList arrayListA0z2 = 001.A0z();
                    Yod yod = c2511LdM.A04;
                    List listA1O = QJb.A1O(QJb.A1a(yod));
                    1Rt r11 = 20Y.A0c(Fv5.A0Q(r10, 100.0f), true);
                    Float fA0d = 7Bs.A0d();
                    1Rt r16 = 2QL.A0Q(r11, (1S9) null, (Float) null, fA0d, (Float) null);
                    int i12 = c2511LdM.A00;
                    NNK nnk = new NNK(iA04, 1, r9, c2511LdM, c2991Llr);
                    C6610NOh c6610NOhA03 = C6610NOh.A03(c2511LdM, 145);
                    C6610NOh c6610NOhA04 = C6610NOh.A03(c2991Llr, 146);
                    C6557NMf c6557NMfA02 = C6557NMf.A02(c2991Llr, 168);
                    csz.A0q(listA1O, 0);
                    C3129Lo5 c3129Lo5 = new C3129Lo5();
                    c3129Lo5.A04 = listA1O;
                    c3129Lo5.A03 = r16;
                    c3129Lo5.A00 = i12;
                    c3129Lo5.A08 = nnk;
                    c3129Lo5.A02 = c4026M8x;
                    c3129Lo5.A01 = 2147483646;
                    c3129Lo5.A09 = false;
                    c3129Lo5.A06 = c6610NOhA03;
                    c3129Lo5.A07 = c6610NOhA04;
                    c3129Lo5.A05 = c6557NMfA02;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(c3129Lo5);
                    1Rt r12 = AbstractC1601L6u.A0U(2QL.A04(r10), 2J6.A09());
                    long jA0E = 2J6.A0E();
                    1Rt r13 = Fv6.A0M(r12, jA0E);
                    int size = yod.size() > 1 ? yod.size() : 0;
                    MigColorScheme migColorScheme2 = c2991Llr.A02;
                    int iCzF = migColorScheme2.CzF();
                    int iCzG = migColorScheme2.CzG();
                    C4435MPk c4435MPk = new C4435MPk();
                    c4435MPk.A05 = 2;
                    c4435MPk.A04 = 5;
                    c4435MPk.A03 = 8;
                    c4435MPk.A01 = 8;
                    c4435MPk.A00 = iCzF;
                    c4435MPk.A02 = iCzG;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C2903LkR c2903LkR = new C2903LkR();
                    c2903LkR.A01 = size;
                    c2903LkR.A00 = i12;
                    c2903LkR.A03 = c4435MPk;
                    c2903LkR.A02 = r13;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(c2903LkR);
                    AbstractC4281MJe abstractC4281MJe = (AbstractC4281MJe) QJb.A13(yod, i12);
                    C2495Ld6 c2495Ld6 = (abstractC4281MJe == null || !(abstractC4281MJe instanceof C3826LzO)) ? null : ((C3826LzO) abstractC4281MJe).A00;
                    1Rt r14 = 2H1.A09(2QL.A0Q(r10, (1S9) null, (Float) null, ANR.A0i(), (Float) null), 2J6.A0D());
                    2QH r15 = 2QH.A04;
                    1Rt r17 = Fv6.A0b(r14, 1S9.A07(r15), Fv6.A05(r15));
                    1Rt r18 = Fv5.A0L(gradientDrawable, 2QL.A0Q(Fv6.A0e(r10, 1S9.A07(2QH.A06), jA0E), (1S9) null, fA0d, (Float) null, (Float) null), 2ZT.A02(r7));
                    if (c2495Ld6 != null) {
                        FbUserSession fbUserSession = c2991Llr.A00;
                        MigColorScheme migColorScheme3 = c2991Llr.A02;
                        AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = c2991Llr.A01;
                        Integer num3 = null;
                        boolean zA05 = AiBotImmersivePreviewTabViewModel.A05(aiBotImmersivePreviewTabViewModel);
                        String str8 = c2495Ld6.A0H;
                        C2495Ld6 c2495Ld6A06 = aiBotImmersivePreviewTabViewModel.A06();
                        if (c2495Ld6A06 != null && (r0 = c2495Ld6A06.A0W) != null) {
                            num3 = (Integer) r0.first;
                        }
                        NIU niuA15 = AbstractC1600L6t.A14(aiBotImmersivePreviewTabViewModel, 5);
                        NIU niuA16 = AbstractC1600L6t.A14(aiBotImmersivePreviewTabViewModel, 6);
                        NIU niuA17 = AbstractC1600L6t.A14(aiBotImmersivePreviewTabViewModel, 7);
                        NIU niuA18 = AbstractC1600L6t.A14(aiBotImmersivePreviewTabViewModel, 8);
                        csz.A0q(fbUserSession, 2);
                        csz.A0g(migColorScheme3);
                        csz.A0q(str8, 5);
                        C3133Lo9 c3133Lo9 = new C3133Lo9();
                        c3133Lo9.A01 = r17;
                        c3133Lo9.A02 = r18;
                        c3133Lo9.A00 = fbUserSession;
                        c3133Lo9.A03 = migColorScheme3;
                        c3133Lo9.A0A = zA05;
                        c3133Lo9.A05 = str8;
                        c3133Lo9.A04 = num3;
                        c3133Lo9.A07 = niuA15;
                        c3133Lo9.A09 = niuA16;
                        c3133Lo9.A06 = niuA17;
                        c3133Lo9.A08 = niuA18;
                        obj3 = c3133Lo9;
                    } else {
                        C3228Lpg c3228Lpg = new C3228Lpg();
                        c3228Lpg.A00 = r17;
                        c3228Lpg.A01 = r18;
                        obj3 = c3228Lpg;
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(obj3);
                    return new 2IP(r20, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                } catch (Throwable th) {
                    r7.A07();
                    throw th;
                }
            case 11:
                Context context = (Context) obj;
                C2438Lbz c2438Lbz = (C2438Lbz) obj9;
                C3839Lzd c3839Lzd = (C3839Lzd) A01(context, c2438Lbz, this);
                String str9 = c2438Lbz.A02;
                if (str9 != null) {
                    Yoq yoq2 = c3839Lzd.A0A;
                    if (str9.equals(yoq2.getValue())) {
                        if (c3839Lzd.A05) {
                            MediaPlayer mediaPlayer8 = c3839Lzd.A00;
                            if (mediaPlayer8 == null) {
                                csz.A0x("audioPlayer");
                                throw 0S4.createAndThrow();
                            }
                            if (mediaPlayer8.isPlaying()) {
                                MediaPlayer mediaPlayer9 = c3839Lzd.A00;
                                if (mediaPlayer9 == null) {
                                    csz.A0x("audioPlayer");
                                    throw 0S4.createAndThrow();
                                }
                                mediaPlayer9.pause();
                            }
                        }
                        c3839Lzd.A03 = (String) yoq2.getValue();
                        yoq2.Fpa((Object) null);
                        mMj = (MMj) 19I.A0F(c3839Lzd.A08);
                        obj8 = C3910M4a.A00;
                    } else {
                        String str10 = c3839Lzd.A03;
                        if (str9.equals(str10)) {
                            yoq2.Fpa(str10);
                            c3839Lzd.A03 = null;
                            if (c3839Lzd.A05) {
                                MediaPlayer mediaPlayer10 = c3839Lzd.A00;
                                if (mediaPlayer10 == null) {
                                    csz.A0x("audioPlayer");
                                    throw 0S4.createAndThrow();
                                }
                                mediaPlayer10.start();
                                mMj = (MMj) 19I.A0F(c3839Lzd.A08);
                                obj8 = C3912M4c.A00;
                            }
                        } else {
                            ((MMj) 19I.A0F(c3839Lzd.A08)).A00(c3839Lzd.requireContext(), c2438Lbz, LifecycleOwnerKt.getLifecycleScope(c3839Lzd));
                            str7 = c2438Lbz.A05;
                            if (str7 != null) {
                                uriA04 = null;
                                try {
                                    uriA04 = 09E.A04(str7);
                                    break;
                                } catch (SecurityException | UnsupportedOperationException unused) {
                                }
                                if (uriA04 != null) {
                                    try {
                                        mediaPlayer = c3839Lzd.A00;
                                        if (mediaPlayer == null) {
                                            csz.A0x("audioPlayer");
                                            throw 0S4.createAndThrow();
                                        }
                                        if (mediaPlayer.isPlaying()) {
                                            mediaPlayer7 = c3839Lzd.A00;
                                            if (mediaPlayer7 == null) {
                                                csz.A0x("audioPlayer");
                                                throw 0S4.createAndThrow();
                                            }
                                            mediaPlayer7.stop();
                                        }
                                        mediaPlayer2 = c3839Lzd.A00;
                                        if (mediaPlayer2 == null) {
                                            csz.A0x("audioPlayer");
                                            throw 0S4.createAndThrow();
                                        }
                                        mediaPlayer2.reset();
                                        c3839Lzd.A05 = false;
                                        c3839Lzd.A03 = null;
                                        c3839Lzd.A0A.Fpa(str9);
                                        mediaPlayer3 = c3839Lzd.A00;
                                        if (mediaPlayer3 == null) {
                                            csz.A0x("audioPlayer");
                                            throw 0S4.createAndThrow();
                                        }
                                        mediaPlayer3.setDataSource(context, uriA04);
                                        mediaPlayer4 = c3839Lzd.A00;
                                        if (mediaPlayer4 == null) {
                                            csz.A0x("audioPlayer");
                                            throw 0S4.createAndThrow();
                                        }
                                        mediaPlayer4.setOnPreparedListener(new C5403Mnn(c3839Lzd, str9));
                                        mediaPlayer5 = c3839Lzd.A00;
                                        if (mediaPlayer5 == null) {
                                            csz.A0x("audioPlayer");
                                            throw 0S4.createAndThrow();
                                        }
                                        mediaPlayer5.setOnCompletionListener(new C5399Mnj(c3839Lzd, 1));
                                        mediaPlayer6 = c3839Lzd.A00;
                                        if (mediaPlayer6 == null) {
                                            csz.A0x("audioPlayer");
                                            throw 0S4.createAndThrow();
                                        }
                                        mediaPlayer6.prepareAsync();
                                    } catch (Exception unused2) {
                                        c3839Lzd.A0A.Fpa((Object) null);
                                        ((MMj) 19I.A0F(c3839Lzd.A08)).A03.Fpa(C3910M4a.A00);
                                        0sS.A0E(C3839Lzd.__redex_internal_original_name, " Failed to play the audio");
                                    }
                                }
                            }
                            19I.A0H(c3839Lzd.A06);
                            FbUserSession fbUserSessionA0E = Fv3.A0E(c3839Lzd.A09);
                            bundle = ((Fragment) c3839Lzd).mArguments;
                            if (bundle != null) {
                                string = bundle.getString("open_thread_id");
                            } else {
                                string = null;
                            }
                            7HZ r19 = MRH.A00(((Fragment) c3839Lzd).mArguments);
                            csz.A0q(fbUserSessionA0E, 0);
                            5zE.A0H(r19, fbUserSessionA0E, string, str9, 0);
                        }
                    }
                    mMj.A03.Fpa(obj8);
                } else {
                    ((MMj) 19I.A0F(c3839Lzd.A08)).A00(c3839Lzd.requireContext(), c2438Lbz, LifecycleOwnerKt.getLifecycleScope(c3839Lzd));
                    str7 = c2438Lbz.A05;
                    if (str7 != null) {
                        uriA04 = null;
                        uriA04 = 09E.A04(str7);
                        if (uriA04 != null) {
                            mediaPlayer = c3839Lzd.A00;
                            if (mediaPlayer == null) {
                                csz.A0x("audioPlayer");
                                throw 0S4.createAndThrow();
                            }
                            if (mediaPlayer.isPlaying()) {
                                mediaPlayer7 = c3839Lzd.A00;
                                if (mediaPlayer7 == null) {
                                    csz.A0x("audioPlayer");
                                    throw 0S4.createAndThrow();
                                }
                                mediaPlayer7.stop();
                            }
                            mediaPlayer2 = c3839Lzd.A00;
                            if (mediaPlayer2 == null) {
                                csz.A0x("audioPlayer");
                                throw 0S4.createAndThrow();
                            }
                            mediaPlayer2.reset();
                            c3839Lzd.A05 = false;
                            c3839Lzd.A03 = null;
                            c3839Lzd.A0A.Fpa(str9);
                            mediaPlayer3 = c3839Lzd.A00;
                            if (mediaPlayer3 == null) {
                                csz.A0x("audioPlayer");
                                throw 0S4.createAndThrow();
                            }
                            mediaPlayer3.setDataSource(context, uriA04);
                            mediaPlayer4 = c3839Lzd.A00;
                            if (mediaPlayer4 == null) {
                                csz.A0x("audioPlayer");
                                throw 0S4.createAndThrow();
                            }
                            mediaPlayer4.setOnPreparedListener(new C5403Mnn(c3839Lzd, str9));
                            mediaPlayer5 = c3839Lzd.A00;
                            if (mediaPlayer5 == null) {
                                csz.A0x("audioPlayer");
                                throw 0S4.createAndThrow();
                            }
                            mediaPlayer5.setOnCompletionListener(new C5399Mnj(c3839Lzd, 1));
                            mediaPlayer6 = c3839Lzd.A00;
                            if (mediaPlayer6 == null) {
                                csz.A0x("audioPlayer");
                                throw 0S4.createAndThrow();
                            }
                            mediaPlayer6.prepareAsync();
                        }
                    }
                    19I.A0H(c3839Lzd.A06);
                    FbUserSession fbUserSessionA0E2 = Fv3.A0E(c3839Lzd.A09);
                    bundle = ((Fragment) c3839Lzd).mArguments;
                    if (bundle != null) {
                        string = bundle.getString("open_thread_id");
                    } else {
                        string = null;
                    }
                    7HZ r110 = MRH.A00(((Fragment) c3839Lzd).mArguments);
                    csz.A0q(fbUserSessionA0E2, 0);
                    5zE.A0H(r110, fbUserSessionA0E2, string, str9, 0);
                }
                return Unit.INSTANCE;
            case 12:
                MotionEvent motionEvent = (MotionEvent) obj;
                View view2 = (View) obj9;
                boolean zA1Q4 = 18m.A1Q(motionEvent, view2);
                C5228Mk7 c5228Mk7 = (C5228Mk7) this.A00;
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    c5228Mk7.A01 = zA1Q4;
                } else if (actionMasked == zA1Q4 || actionMasked == 3) {
                    c5228Mk7.A01 = false;
                }
                C5228Mk7.A00(motionEvent, view2, c5228Mk7);
                return Unit.INSTANCE;
            case 13:
                String str11 = (String) obj;
                ((2Vu) this.A00).A04(new NN4(Dhh.A0C(obj9, str11), str11, 0));
                return Unit.INSTANCE;
            case 14:
                String str12 = (String) obj9;
                csz.A0o(str12);
                C3598Lvf c3598Lvf = (C3598Lvf) this.A00;
                1Rt r21 = C3598Lvf.A0C;
                return new BmV(c3598Lvf.A01, 1Rt.A02, c3598Lvf.A03, c3598Lvf.A04, str12, c3598Lvf.A00);
            case 15:
                2Gk r22 = (2Gk) obj;
                csz.A0q(r22, 0);
                C2671Lgh c2671Lgh = (C2671Lgh) this.A00;
                FbUserSession fbUserSession2 = c2671Lgh.A00;
                96v r23 = c2671Lgh.A01;
                20X r24 = 1Rt.A02;
                1NX r25 = MRQ.A00(fbUserSession2, null, r24, r23, false);
                long j2 = 2Zc.A01;
                csz.A0n(r25);
                int iA05 = AbstractC1603L6w.A03(r25, r22, j2);
                1NX r26 = MRQ.A00(c2671Lgh.A00, null, r24, c2671Lgh.A01, true);
                csz.A0n(r26);
                int iA06 = AbstractC1603L6w.A03(r26, r22, j2);
                FbUserSession fbUserSession3 = c2671Lgh.A00;
                96v r27 = c2671Lgh.A01;
                csz.A0q(fbUserSession3, 0);
                csz.A0q(r27, 1);
                C2846LjW c2846LjW = new C2846LjW();
                c2846LjW.A02 = fbUserSession3;
                c2846LjW.A03 = r27;
                c2846LjW.A00 = iA05;
                c2846LjW.A01 = iA06;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c2846LjW;
            case 16:
                LC0 lc0 = (LC0) obj9;
                int iA1S = 18m.A1S(obj, lc0);
                C3650LwW c3650LwW = (C3650LwW) this.A00;
                MigColorScheme migColorScheme4 = c3650LwW.A01;
                csz.A0q(migColorScheme4, 0);
                lc0.A04.setColor(migColorScheme4.BEe());
                TextView textView = lc0.A05;
                AbstractC1601L6u.A1L(textView, migColorScheme4);
                lc0.invalidate();
                textView.setText(c3650LwW.A02);
                boolean z10 = c3650LwW.A03;
                AnimatorSet animatorSet = lc0.A03;
                if (z10) {
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    lc0.A01 = 0.0f;
                    lc0.A02 = 0.0f;
                    lc0.A00 = 0.0f;
                    textView.setAlpha(0.0f);
                    textView.setScaleX(0.3f);
                    textView.setScaleY(0.3f);
                    lc0.invalidate();
                    List listAsList = Arrays.asList(C6614NOl.A03(lc0, 106), C6614NOl.A03(lc0, 107), C6614NOl.A03(lc0, 108));
                    ArrayList arrayListA02 = 39B.A02(listAsList);
                    int i13 = 0;
                    for (Object obj10 : listAsList) {
                        int i14 = i13 + 1;
                        if (i13 < 0) {
                            3Bc.A0L();
                            throw 0S4.createAndThrow();
                        }
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setDuration(250L);
                        valueAnimatorOfFloat.setStartDelay((((long) i13) * 200) + 400);
                        AbstractC1601L6u.A1B(valueAnimatorOfFloat);
                        valueAnimatorOfFloat.addUpdateListener(new C5352Mmw(lc0, obj10, 2));
                        arrayListA02.add(valueAnimatorOfFloat);
                        i13 = i14;
                    }
                    Float fA0d2 = 7Bs.A0d();
                    List listAsList2 = Arrays.asList(7Bs.A1b("scaleY", fA0d2, 02y.A00("alpha", fA0d2), 02y.A00("scaleX", fA0d2)));
                    ArrayList arrayListA03 = 39B.A02(listAsList2);
                    Iterator it2 = listAsList2.iterator();
                    while (it2.hasNext()) {
                        02y r28 = 18k.A1B(it2);
                        String str13 = (String) r28.first;
                        float fA02 = 18k.A02(r28.second);
                        float[] fArr = new float[iA1S];
                        fArr[0] = fA02;
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, str13, fArr);
                        objectAnimatorOfFloat.setDuration(250L);
                        objectAnimatorOfFloat.setStartDelay(800L);
                        AbstractC1601L6u.A1B(objectAnimatorOfFloat);
                        arrayListA03.add(objectAnimatorOfFloat);
                    }
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(QJb.A1D(arrayListA03, arrayListA02));
                    0Hq.A00(animatorSet2);
                    lc0.A03 = animatorSet2;
                } else {
                    if (animatorSet != null) {
                        animatorSet.cancel();
                    }
                    lc0.A03 = null;
                    lc0.A01 = 1.0f;
                    lc0.A02 = 1.0f;
                    lc0.A00 = 1.0f;
                    textView.setAlpha(1.0f);
                    textView.setScaleX(1.0f);
                    textView.setScaleY(1.0f);
                    lc0.invalidate();
                }
                sl6 = C1629L7w.A03(lc0, 112);
                return new 2bA(sl6);
            case 17:
                2Gk r29 = (2Gk) obj;
                boolean zA1Q5 = 18m.A1Q(r29, obj9);
                C3167Loh c3167Loh = (C3167Loh) this.A00;
                if (!c3167Loh.A0D) {
                    z = obj9 != c3167Loh.A03;
                }
                boolean zA1W = 001.A1W(obj9, EnumC4063MAi.PREFERENCES);
                NQY nqy = c3167Loh.A02;
                C2537LeL c2537LeL = nqy instanceof C2537LeL ? (C2537LeL) nqy : null;
                if (!(nqy instanceof C2538LeM) || (c2538LeM = (C2538LeM) nqy) == null || (list = c2538LeM.A00) == null) {
                    list = QJa.A00;
                }
                int i15 = c3167Loh.A00;
                long jA0d = 2J6.A0d(64);
                int iFzs2 = (i15 - r29.Fzs(jA0d)) - Fv4.A01(r29, 68);
                if (iFzs2 < 0) {
                    iFzs2 = 0;
                }
                String strA0I = 2ZT.A0I(r29, zA1W ? 2132026011 : 2132026006);
                if (!list.isEmpty()) {
                    i4 = 2132026016;
                } else if (csz.areEqual(c3167Loh.A02, C5766MvC.A00) || csz.areEqual(c3167Loh.A02, C5765MvB.A00)) {
                    i4 = 2132026034;
                } else {
                    i4 = 2132026024;
                    if (zA1W) {
                        i4 = 2132025984;
                    }
                }
                String strA0I2 = 2ZT.A0I(r29, i4);
                20X r30 = 1Rt.A02;
                1Rt r87 = Fv4.A0U(2H1.A09(r30, ((long) c3167Loh.A00) | 9221401712017801216L), 1gz.A0H, c3167Loh.A04);
                ArrayList arrayListA0z3 = 001.A0z();
                2JS r58 = 2JS.A04;
                1Rt r31 = 2H1.A09(r30, jA0d);
                long jA09 = 2J6.A09();
                1S9 r32 = 1S9.A06(jA09);
                long jA0M = 2J6.A0M();
                1Rt r33 = 2H1.A0s(r31, r32, 1S9.A06(jA0M), 1S9.A06(jA0M));
                Float fValueOf = Float.valueOf(0.0f);
                1Rt r64 = 2QL.A0Q(r33, (1S9) null, (Float) null, fValueOf, (Float) null);
                ArrayList arrayListA0z4 = 001.A0z();
                2JR r59 = 2JR.A03;
                long jA0C = 2J6.A0C();
                boolean z11 = !z;
                1Rt r53 = 20Y.A0T(20Y.A0e(Fv4.A0V(Fv3.A0U(Fv4.A0S(r30, jA0C)), r29, 2132026022), z11), new L7L(3, c3167Loh, obj9, z));
                ArrayList arrayListA0z5 = 001.A0z();
                MigColorScheme migColorScheme5 = c3167Loh.A04;
                1i4 r34 = 1i4.A1t;
                1zw r35 = 1zw.A05;
                2HT r36 = 2HT.A0J;
                Integer num4 = 0Rv.A01;
                arrayListA0z5.add(new 8zP(ImageView.ScaleType.CENTER_INSIDE, r34, r35, (1Rt) null, r36, migColorScheme5, num4));
                arrayListA0z4.add(new 2JV(r53, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r58, r59, (5tT) null, (String) null, arrayListA0z5, false));
                20V r38 = 20V.A03;
                2QF r37 = 2QF.A0B;
                2Qs r39 = 2Qs.A02;
                Float fValueOf2 = Float.valueOf(1.0f);
                1Rt r310 = 2Jv.A0A(2QL.A0Q(r30, (1S9) null, fValueOf2, fValueOf2, (Float) null), zA1Q5);
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                5dD r311 = 1VA.A03;
                2QN r312 = 2QN.A04;
                arrayListA0z4.add(new 2QO(alignment, truncateAt, r311, (5nA) null, r310, r39, r312, r37, (5Dq) null, r38, migColorScheme5, (4Yd) null, (4Yc) null, strA0I, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, zA1Q5, false, zA1Q5, false, false, false, false));
                1Rt r54 = Fv4.A0S(r30, jA0C);
                ArrayList arrayListA0z6 = 001.A0z();
                arrayListA0z6.add(new FzO(new 2LP((1PS) null, (Function0) null, new C6604NOb(6, c3167Loh, z)), (1Rt) null, B4p.A03, migColorScheme5, 2ZT.A0I(r29, 2132026023), z11, false));
                arrayListA0z4.add(new 2JV(r54, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r58, r59, (5tT) null, (String) null, arrayListA0z6, false));
                arrayListA0z3.add(new 2JV(r64, (1S9) null, (1S9) null, (1S9) null, (2JS) null, r58, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                1Rt r313 = Fv4.A0R(r30, iFzs2);
                long jA07 = ANS.A07();
                1PS r111 = r29.A0D;
                04s r40 = r111.A03.A01;
                XTE xte = r40.A06;
                boolean z12 = r40.A0O;
                boolean z13 = r40.A0g;
                Integer num5 = 0Rv.A00;
                8ek r41 = Fv3.A0b(r111);
                if (zA1W && c2537LeL != null) {
                    String strA0I3 = 2ZT.A0I(r41, 2132026009);
                    String strA0I4 = 2ZT.A0I(r41, 2132026010);
                    boolean z14 = c3167Loh.A0E;
                    Function0 function4 = c3167Loh.A08;
                    jA0G2 = 2J6.A0G();
                    8ek.A02(new GYW(ANS.A0P(r30, jA0G2), migColorScheme5, strA0I3, strA0I4, "homebase_calendar_import_switch", function4, z14, z11), r41, "import");
                    if (z14) {
                        8ek.A02(new GYW(ANS.A0P(r30, 2J6.A0E()), migColorScheme5, 2ZT.A0I(r41, 2132026007), 2ZT.A0I(r41, 2132026008), "homebase_calendar_edit_switch", c3167Loh.A07, c3167Loh.A0C, z11), r41, "edit");
                    }
                } else if (c2537LeL != null) {
                    String strA0I5 = 2ZT.A0I(r41, 2132026003);
                    20V r65 = 20V.A04;
                    2QF r62 = 2QF.A0D;
                    1S9 r42 = Fv5.A0o();
                    jA0G2 = 2J6.A0G();
                    8ek.A02(new 2QO(alignment, truncateAt, r311, (5nA) null, 2H1.A0s(r30, r42, 1S9.A06(jA0G2), Fv5.A0l()), (2Qs) null, r312, r62, (5Dq) null, r65, migColorScheme5, (4Yd) null, (4Yc) null, strA0I5, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, zA1Q5, false, zA1Q5, false, false, false, false), r41, "description");
                    8ek.A05(r41, c2537LeL.A00, C6608NOf.A01(94), new L7P(3, c3167Loh, z));
                } else {
                    if (list.isEmpty()) {
                        NQY nqy2 = c3167Loh.A02;
                        if (csz.areEqual(nqy2, C5767MvD.A00)) {
                            i5 = 2132025996;
                        } else {
                            boolean zAreEqual = csz.areEqual(nqy2, C5765MvB.A00);
                            i5 = 2132026005;
                            if (zAreEqual) {
                                i5 = 2132026004;
                            }
                        }
                    } else if ((list instanceof Collection) && list.isEmpty()) {
                        i5 = 2132026001;
                    } else {
                        Iterator it3 = list.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                i5 = 2132026001;
                            } else if (((CP2) it3.next()).A00 == num4) {
                                i5 = 2132025998;
                            }
                        }
                    }
                    String strA0I6 = 2ZT.A0I(r41, i5);
                    20V r66 = 20V.A04;
                    2QF r63 = 2QF.A0D;
                    1S9 r43 = Fv5.A0o();
                    jA0G2 = 2J6.A0G();
                    8ek.A02(new 2QO(alignment, truncateAt, r311, (5nA) null, Fv6.A0Z(r30, r43, jA0G2), (2Qs) null, r312, r63, (5Dq) null, r66, migColorScheme5, (4Yd) null, (4Yc) null, strA0I6, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, zA1Q5, false, zA1Q5, false, false, false, false), r41, "status");
                }
                arrayListA0z3.add(new 8er((6C6) null, (6CF) null, (5yA) null, (9S6) null, (2Cj) null, r313, (2rI) null, (5pK) null, 9Pv.A0A(r111, xte, AbstractC1601L6u.A03(r111, zA1Q5 ? 1 : 0, jA07), z12, z13), r41.A01, (62i) null, (9Ua) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (1S9) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, num5, (List) null, (Function0) null, (Function0) null, (1X4) null, (1X4) null, zA1Q5, zA1Q5, zA1Q5, zA1Q5, false));
                FbUserSession fbUserSession4 = c3167Loh.A01;
                if (z || csz.areEqual(c3167Loh.A02, C5767MvD.A00) || (c2537LeL != null && c3167Loh.A05 == null)) {
                    z2 = false;
                    if (z) {
                        r82 = 8fq.A03;
                    }
                    arrayListA0z3.add(new GZB(fbUserSession4, (1i4) null, new 2LP((1PS) null, (Function0) null, C6616NOn.A02(obj9, c3167Loh, 64)), 2QL.A0Q(2H1.A0n(r30, 1S9.A06(jA0G2), 1S9.A06(jA09), 1S9.A06(jA0G2)), (1S9) null, (Float) null, fValueOf, (Float) null), 9A8.A03, r82, migColorScheme5, strA0I2, (CharSequence) null, z2));
                    return new 2IP(r87, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
                }
                z2 = true;
                r82 = 8fq.A02;
                arrayListA0z3.add(new GZB(fbUserSession4, (1i4) null, new 2LP((1PS) null, (Function0) null, C6616NOn.A02(obj9, c3167Loh, 64)), 2QL.A0Q(2H1.A0n(r30, 1S9.A06(jA0G2), 1S9.A06(jA09), 1S9.A06(jA0G2)), (1S9) null, (Float) null, fValueOf, (Float) null), 9A8.A03, r82, migColorScheme5, strA0I2, (CharSequence) null, z2));
                return new 2IP(r87, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false);
            case 18:
                GCq gCq = (GCq) obj9;
                csz.A0o(gCq);
                C3168Loi c3168Loi = (C3168Loi) this.A00;
                FbUserSession fbUserSession5 = c3168Loi.A00;
                MigColorScheme migColorScheme6 = c3168Loi.A03;
                csz.A0n(fbUserSession5);
                csz.A0f(migColorScheme6);
                c3362Lrq = new C2756Li4();
                c3362Lrq.A00 = fbUserSession5;
                c3362Lrq.A01 = gCq;
                c3362Lrq.A02 = migColorScheme6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3362Lrq;
            case 19:
                String str14 = (String) obj;
                InterfaceC6655NQa interfaceC6655NQa = (InterfaceC6655NQa) obj9;
                C1788LFf c1788LFf = (C1788LFf) A01(str14, interfaceC6655NQa, this);
                c1788LFf.A07 = str14;
                c1788LFf.A05 = interfaceC6655NQa;
                C1788LFf.A01(c1788LFf);
                return Unit.INSTANCE;
            case 20:
                String strA0u = ANR.A0u(obj);
                csz.A0o(obj9);
                if (strA0u.length() > 0) {
                    HomebaseChatEditorDialogFragment homebaseChatEditorDialogFragment = (HomebaseChatEditorDialogFragment) this.A00;
                    fum fumVar2 = homebaseChatEditorDialogFragment.A05;
                    if (fumVar2 != null) {
                        fumVar2.invoke(strA0u, obj9);
                    }
                    if (!homebaseChatEditorDialogFragment.isAdded() || homebaseChatEditorDialogFragment.getParentFragmentManager().A1W()) {
                        homebaseChatEditorDialogFragment.A1P();
                    } else {
                        homebaseChatEditorDialogFragment.A1O();
                    }
                }
                return Unit.INSTANCE;
            case 21:
                TextView textView2 = (TextView) obj9;
                boolean zA1S3 = 18m.A1S(obj, textView2);
                C3651LwX c3651LwX = (C3651LwX) this.A00;
                textView2.setText(c3651LwX.A01);
                textView2.setTextSize(16.0f);
                textView2.setTextColor(c3651LwX.A00);
                textView2.setFocusable(zA1S3);
                textView2.setClickable(zA1S3);
                textView2.setOnClickListener(c3651LwX.A02);
                textView2.setOnKeyListener(new ViewOnKeyListenerC5446Mq1(c3651LwX, 0));
                sl6 = C1629L7w.A03(textView2, 130);
                return new 2bA(sl6);
            case 22:
                MK7 mk7 = (MK7) obj9;
                csz.A0o(mk7);
                C2995Llv c2995Llv = (C2995Llv) this.A00;
                FbUserSession fbUserSession6 = c2995Llv.A01;
                MontageCard montageCard = mk7.A01;
                P3X p3x = c2995Llv.A04;
                DecelerateInterpolator decelerateInterpolator = C3293Lqj.A03;
                18m.A1A(fbUserSession6, montageCard, p3x);
                c3362Lrq = new C3293Lqj();
                c3362Lrq.A00 = fbUserSession6;
                c3362Lrq.A02 = montageCard;
                c3362Lrq.A01 = p3x;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3362Lrq;
            case 23:
                C4313MKk c4313MKk = (C4313MKk) obj9;
                csz.A0q(c4313MKk, 1);
                C3540Luj c3540Luj = (C3540Luj) this.A00;
                1Rt r44 = C3540Luj.A07;
                FbUserSession fbUserSession7 = c3540Luj.A00;
                User user = c4313MKk.A02;
                ThreadSummary threadSummary = c4313MKk.A00;
                MigColorScheme migColorScheme7 = c4313MKk.A01;
                InterfaceC6725NSt interfaceC6725NSt = c3540Luj.A03;
                1Rt r45 = 20Y.A0R(20Y.A0f(1Rt.A02, true), C3540Luj.A03(c4313MKk));
                csz.A0n(fbUserSession7);
                csz.A0q(interfaceC6725NSt, 1);
                csz.A0h(migColorScheme7);
                c3362Lrq = new OMl();
                c3362Lrq.A00 = fbUserSession7;
                c3362Lrq.A03 = interfaceC6725NSt;
                c3362Lrq.A05 = user;
                c3362Lrq.A02 = threadSummary;
                c3362Lrq.A04 = migColorScheme7;
                c3362Lrq.A01 = r45;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3362Lrq;
            case 24:
                TextView textView3 = (TextView) obj9;
                C5413MpU c5413MpU = new C5413MpU(A01(obj, textView3, this), 1);
                textView3.addTextChangedListener(c5413MpU);
                sl6 = C6569NMr.A03(textView3, c5413MpU, 135);
                return new 2bA(sl6);
            case 25:
            case 26:
                boolean zA1V2 = 001.A1V(obj);
                Dhg.A1I(obj9);
                MsgrQuicksnapReactionDetailBottomSheetFragment.A09((MsgrQuicksnapReactionDetailBottomSheetFragment) this.A00, zA1V2);
                return Unit.INSTANCE;
            case 27:
                1xS r46 = (1xS) obj9;
                csz.A0o(r46);
                MessengerExternalMediaResource messengerExternalMediaResource = (MessengerExternalMediaResource) r46.A01;
                C2931Lkt c2931Lkt = (C2931Lkt) this.A00;
                InterfaceC6707NSb interfaceC6707NSb = c2931Lkt.A04;
                MYV myv = c2931Lkt.A01;
                int iCzP = c2931Lkt.A03.CzP();
                18m.A1B(interfaceC6707NSb, messengerExternalMediaResource, myv);
                c3362Lrq = new C2857Ljh();
                c3362Lrq.A03 = interfaceC6707NSb;
                c3362Lrq.A02 = messengerExternalMediaResource;
                c3362Lrq.A01 = myv;
                c3362Lrq.A00 = iCzP;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3362Lrq;
            case 28:
                int iA00 = 001.A00(obj9);
                C3438Lt4 c3438Lt4 = (C3438Lt4) this.A00;
                5jK r47 = C3438Lt4.A0C;
                return iA00 == 0 ? c3438Lt4.A00 : c3438Lt4.A01;
            case 29:
                2tQ r48 = (2tQ) obj;
                long j3 = ((2Zc) obj9).A00;
                csz.A0q(r48, 0);
                C3610Lvr c3610Lvr = (C3610Lvr) this.A00;
                Context context2 = ((2Gk) r48).A0D.A0B;
                float f = 18l.A09(context2).fontScale;
                int iA07 = C3610Lvr.A03(r48, c3610Lvr, j3);
                hVi hvi = c3610Lvr.A03;
                int i16 = hvi.A05;
                int i17 = iA07 - i16;
                20X r112 = 1Rt.A02;
                1Rt r210 = 2H1.A0U(r112, Fv5.A0p());
                20V r113 = C3610Lvr.A06;
                int i18 = 2R4.A04(r113).textSizeSp;
                Typeface typefaceA07 = Fv5.A07(context2, r113);
                for (float fMax = i18 * f; fMax > 12.0f; fMax = Math.max(fMax - 1.0f, 12.0f)) {
                    5y9 r114 = 9GH.A00(new 2IP(r210, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(C3610Lvr.A05(typefaceA07, r48, c3610Lvr, fMax, i18, i17)), false), r48, j3);
                    if ((r114 != null ? r114.getHeight() : 0) <= i17) {
                        jA03 = Fv3.A03(28.0f * f);
                        float f2 = fMax;
                        r4 = 9GH.A00(new 2IP(r210, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(C3610Lvr.A05(typefaceA07, r48, c3610Lvr, f2, i18, i17)), false), r48, j3);
                        if (r4 != null) {
                            height = r4.getHeight();
                        } else {
                            height = 0;
                        }
                        int i19 = i17 - height;
                        jA0G = 2J6.A0G();
                        iFzs = (i19 - r48.Fzs(jA0G)) / r48.Fzs(jA03);
                        2JS r314 = 2JS.A04;
                        1Rt r315 = 2H1.A0S(2H1.A02(r210), ANT.A0U(i16));
                        arrayListA0z = 001.A0z();
                        if (iFzs > 0) {
                            String strA0I7 = 2ZT.A0I(r48, 2132036007);
                            int iA01 = 2ZT.A00(r48, hvi.A0i.foreground);
                            20V r49 = C3610Lvr.A07;
                            arrayListA0z.add(8hY.A03(Fv5.A07(context2, r49), TextUtils.TruncateAt.END, r48, Fv6.A0M(r112, jA0G), 2Qs.A02, 1S9.A06(jA03), strA0I7, iA01, 0, iFzs, -11617328, Fv3.A03(AbstractC1600L6t.A04(r49) * f)));
                        }
                        arrayListA0z.add(C3610Lvr.A05(typefaceA07, r48, c3610Lvr, f2, i18, i17));
                        return new 2IP(r315, (1S9) null, (1S9) null, (2JS) null, r314, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                }
                jA03 = Fv3.A03(28.0f * f);
                float f3 = fMax;
                r4 = 9GH.A00(new 2IP(r210, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 18l.A0w(C3610Lvr.A05(typefaceA07, r48, c3610Lvr, f3, i18, i17)), false), r48, j3);
                if (r4 != null) {
                    height = r4.getHeight();
                } else {
                    height = 0;
                }
                int i110 = i17 - height;
                jA0G = 2J6.A0G();
                iFzs = (i110 - r48.Fzs(jA0G)) / r48.Fzs(jA03);
                2JS r316 = 2JS.A04;
                1Rt r317 = 2H1.A0S(2H1.A02(r210), ANT.A0U(i16));
                arrayListA0z = 001.A0z();
                if (iFzs > 0) {
                    String strA0I8 = 2ZT.A0I(r48, 2132036007);
                    int iA02 = 2ZT.A00(r48, hvi.A0i.foreground);
                    20V r410 = C3610Lvr.A07;
                    arrayListA0z.add(8hY.A03(Fv5.A07(context2, r410), TextUtils.TruncateAt.END, r48, Fv6.A0M(r112, jA0G), 2Qs.A02, 1S9.A06(jA03), strA0I8, iA02, 0, iFzs, -11617328, Fv3.A03(AbstractC1600L6t.A04(r410) * f)));
                }
                arrayListA0z.add(C3610Lvr.A05(typefaceA07, r48, c3610Lvr, f3, i18, i17));
                return new 2IP(r317, (1S9) null, (1S9) null, (2JS) null, r316, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            case 30:
                2tQ r50 = (2tQ) obj;
                long j4 = ((2Zc) obj9).A00;
                csz.A0n(r50);
                C3610Lvr c3610Lvr2 = (C3610Lvr) this.A00;
                int iA08 = C3610Lvr.A03(r50, c3610Lvr2, j4);
                int i20 = c3610Lvr2.A03.A0i.foreground;
                c3362Lrq = new C2676Lgm();
                c3362Lrq.A00 = iA08;
                c3362Lrq.A01 = i20;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3362Lrq;
            case 31:
                View view3 = (View) obj9;
                boolean zA1U = 18m.A1U(obj, view3);
                Resources resources = view3.getResources();
                csz.A0a(resources);
                C3640LwM c3640LwM = (C3640LwM) this.A00;
                String str15 = c3640LwM.A01;
                int i21 = c3640LwM.A00;
                csz.A0o(str15);
                8fX r51 = (8fX) 195.A02(229382);
                2Wr r52 = r51.A00(RoE.A01(resources, r51, 0Rv.A0C, str15, i21));
                if (r52 != null) {
                    r52.close();
                    view3.setVisibility(4);
                } else {
                    view3.setVisibility(zA1U ? 1 : 0);
                }
                sl6 = C1617L7k.A04(view3, 61);
                return new 2bA(sl6);
            case 32:
                ImageView imageView = (ImageView) obj9;
                boolean zA1S4 = 18m.A1S(obj, imageView);
                Sm4 sm4 = (Sm4) ((C3643LwP) this.A00).A02.A01.getValue();
                if (sm4 != null) {
                    r2 = new 4sd(sm4);
                    r2.AAj(zA1S4);
                    r2.FcU(0.0f);
                } else {
                    r2 = 4HX.A0I().A0C(1i4.A2Y, 1zw.A08, -1);
                }
                imageView.setImageDrawable(r2);
                sl6 = C1617L7k.A04(imageView, 62);
                return new 2bA(sl6);
            case 33:
                ImageView imageView2 = (ImageView) obj9;
                if (((C3643LwP) A01(obj, imageView2, this)).A00 > 0) {
                    4sd drawable = imageView2.getDrawable();
                    if ((drawable instanceof 4sd) && (r1 = drawable) != null) {
                        r1.stop();
                        r1.FL5();
                    }
                }
                sl6 = L75.A04(115);
                return new 2bA(sl6);
            case 34:
                String str16 = (String) obj;
                String str17 = (String) obj9;
                C3326LrG c3326LrG = (C3326LrG) A01(str16, str17, this);
                long j5 = C3326LrG.A04;
                LDP ldp = c3326LrG.A02;
                ldp.A08.A00(str16);
                NHX.A00(ldp, str17, ViewModelKt.getViewModelScope(ldp), 6);
                return Unit.INSTANCE;
            case 35:
                2tQ r55 = (2tQ) obj;
                csz.A0q(r55, 0);
                return C3638LwK.A06(r55, r55, (C3638LwK) this.A00, false);
            case 36:
                C2409LbW c2409LbW = (C2409LbW) obj;
                csz.A0q(c2409LbW, 0);
                L9j l9j = (L9j) this.A00;
                C2486Lcu c2486LcuA02 = L9j.A02(l9j);
                ThreadKey threadKey = c2486LcuA02.A04;
                if (threadKey != null) {
                    190.A03(98787);
                    FbUserSession fbUserSession8 = l9j.A04;
                    if (fbUserSession8 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    Context context3 = l9j.A00;
                    if (context3 == null) {
                        csz.A0x("context");
                        throw 0S4.createAndThrow();
                    }
                    NavigationTrigger navigationTrigger = c2486LcuA02.A05;
                    C5846MwV c5846MwV = l9j.A0d;
                    C4643MXr c4643MXr = (C4643MXr) l9j.A0f.getValue();
                    Note note = l9j.A0A;
                    if (note == null) {
                        AbstractC1600L6t.A19();
                        throw 0S4.createAndThrow();
                    }
                    19I.A0H(l9j.A0a);
                    if (l9j.A04 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    C5986Myn c5986Myn = new C5986Myn(context3, note, null, c2486LcuA02, c4643MXr, c5846MwV, Fzg.A00(), L9j.__redex_internal_original_name, false, false);
                    Context context4 = l9j.A00;
                    if (context4 == null) {
                        csz.A0x("context");
                        throw 0S4.createAndThrow();
                    }
                    FbUserSession fbUserSession9 = l9j.A04;
                    if (fbUserSession9 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    HOp hOpA00 = HOp.A00(fbUserSession8, threadKey, navigationTrigger, c5986Myn, ImmutableList.of(new 4te(fbUserSession9, context4)));
                    String str18 = c2409LbW.A00;
                    String strA0w = 4HW.A0w();
                    AlO alO = new AlO();
                    ((6Eb) alO).A08 = "";
                    alO.A02 = str18;
                    ((6Eb) alO).A0A = strA0w;
                    5qS r56 = new 5qS(alO);
                    FbUserSession fbUserSession10 = l9j.A04;
                    if (fbUserSession10 == null) {
                        csz.A0x("fbUserSession");
                        throw 0S4.createAndThrow();
                    }
                    hOpA00.FdH(fbUserSession10, (5zX) null, r56, "NOTES_SUGGESTED_REPLY", (String) null);
                }
                return Unit.INSTANCE;
            case 37:
                NotePromptResponse notePromptResponse = (NotePromptResponse) obj;
                int iA09 = 001.A00(obj9);
                boolean z15 = false;
                csz.A0q(notePromptResponse, 0);
                C4672MYu c4672MYu = (C4672MYu) ((C5814Mvy) ((C3082LnK) this.A00).A05).A00;
                if (c4672MYu.A04.E4M()) {
                    String str19 = c4672MYu.A03.A00;
                    User user2 = notePromptResponse.A03;
                    String str20 = user2.A18;
                    if (str19.equals(str20)) {
                        4ax r57 = (4ax) 19I.A0F(c4672MYu.A05);
                        long j6 = notePromptResponse.A01;
                        csz.A0a(str20);
                        Long lA0A = 39F.A0A(str20);
                        r57.A0H(j6, lA0A != null ? lA0A.longValue() : 0L, false, iA09);
                        LFS.A01(c4672MYu.A04, notePromptResponse, c4672MYu.A07, c4672MYu.A09);
                    } else if (user2.A1o) {
                        boolean zAreEqual2 = csz.areEqual(str20, notePromptResponse.A02.A06.A18);
                        4ax r60 = (4ax) 19I.A0F(c4672MYu.A05);
                        long j7 = notePromptResponse.A01;
                        csz.A0a(str20);
                        long jA05 = 18n.A05(39F.A0A(str20));
                        if (zAreEqual2 && ((str6 = notePromptResponse.A04) == null || str6.length() == 0)) {
                            z15 = true;
                        }
                        r60.A0H(j7, jA05, z15, iA09);
                        if (zAreEqual2 && ((str5 = notePromptResponse.A04) == null || str5.length() == 0)) {
                            C4672MYu.A00(c4672MYu, user2);
                        } else {
                            NIB.A03(notePromptResponse, c4672MYu, c4672MYu.A02, 58);
                        }
                    }
                }
                return Unit.INSTANCE;
            case 38:
                fumVar = ((C3493Ltx) A01(obj, obj9, this)).A0A;
                if (fumVar != null) {
                    fumVar.invoke(obj, obj9);
                }
                return Unit.INSTANCE;
            case 39:
                csz.A0o(obj9);
                ((C3493Ltx) this.A00).A08.invoke(obj9);
                return Unit.INSTANCE;
            case 40:
                ?? r61 = (M2U) obj9;
                boolean zA1U2 = 18m.A1U(obj, (Object) r61);
                19p.A00(18m.A0F().A00(18l.A08((View) r61)));
                C3658Lwe c3658Lwe = (C3658Lwe) this.A00;
                r61.A00 = c3658Lwe.A01.CyI();
                M2U.A02(r61, zA1U2);
                r61.A01 = c3658Lwe.A01.ChD();
                M2U.A00(r61, c3658Lwe.A01.Ch2());
                sl6 = C6559NMh.A02(r61, 38);
                return new 2bA(sl6);
            case 41:
                M2U m2u = (M2U) obj9;
                m2u.A09.setOnClickListener(new ViewOnClickListenerC5443Mpy(A01(obj, m2u, this), 31));
                sl6 = C6559NMh.A02(m2u, 39);
                return new 2bA(sl6);
            case 42:
                ?? r67 = (M2U) obj9;
                csz.A0n(obj);
                csz.A0o((Object) r67);
                19p.A00(18m.A0F().A00(18l.A08((View) r67)));
                C3658Lwe c3658Lwe2 = (C3658Lwe) this.A00;
                if (c3658Lwe2.A04) {
                    int i22 = c3658Lwe2.A00;
                    r67.A0d(i22, i22);
                } else {
                    r67.A0b();
                }
                i2 = 9;
                sl6 = new L7B(i2);
                return new 2bA(sl6);
            case 43:
                View view4 = (View) obj9;
                csz.A0n(obj);
                csz.A0o(view4);
                View viewFindViewById = view4.findViewById(2131431110);
                String str21 = ((C3658Lwe) this.A00).A02;
                if (str21 != null && viewFindViewById != null) {
                    viewFindViewById.setContentDescription(str21);
                    viewFindViewById.setImportantForAccessibility(0);
                }
                sl6 = C6559NMh.A02(viewFindViewById, 40);
                return new 2bA(sl6);
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                View view5 = (View) obj;
                MotionEvent motionEvent2 = (MotionEvent) obj9;
                return Boolean.valueOf(((MMF) A01(view5, motionEvent2, this)).A00(motionEvent2, view5, null));
            case 45:
                int iA010 = 001.A00(obj);
                int iA011 = 001.A00(obj9);
                function2 = ((C3605Lvm) this.A00).A0E;
                C3854M0m c3854M0m = new C3854M0m();
                c3854M0m.A00 = iA010;
                c3854M0m.A01 = iA011;
                obj7 = c3854M0m;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function2.invoke(obj7);
                return Unit.INSTANCE;
            case 46:
                int iA012 = 001.A00(obj);
                int iA013 = 001.A00(obj9);
                function2 = ((C3605Lvm) this.A00).A0E;
                C3855M0n c3855M0n = new C3855M0n();
                c3855M0n.A00 = iA012;
                c3855M0n.A01 = iA013;
                obj7 = c3855M0n;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function2.invoke(obj7);
                return Unit.INSTANCE;
            case 47:
                StatusElementModel statusElementModel = (StatusElementModel) obj;
                String str22 = (String) obj9;
                function2 = ((C3605Lvm) A01(statusElementModel, str22, this)).A0E;
                C3852M0k c3852M0k = new C3852M0k();
                c3852M0k.A00 = statusElementModel;
                c3852M0k.A01 = str22;
                obj7 = c3852M0k;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function2.invoke(obj7);
                return Unit.INSTANCE;
            case 48:
                boolean zA1V3 = 001.A1V(obj9);
                function2 = ((C3605Lvm) this.A00).A0E;
                C3851M0j c3851M0j = new C3851M0j();
                c3851M0j.A00 = (StatusElementModel) obj;
                c3851M0j.A01 = zA1V3;
                obj7 = c3851M0j;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function2.invoke(obj7);
                return Unit.INSTANCE;
            case 49:
                C2451LcI c2451LcI = (C2451LcI) obj;
                csz.A0q(c2451LcI, 0);
                if (obj2 != null) {
                    ((FriendStatusViewerDelegate) this.A00).A0U.put(c2451LcI.A02, obj9);
                }
                FriendStatusViewerDelegate friendStatusViewerDelegate = (FriendStatusViewerDelegate) this.A00;
                if (!csz.areEqual(friendStatusViewerDelegate.A0M, c2451LcI)) {
                    StatusViewerViewModel statusViewerViewModel = friendStatusViewerDelegate.A0N;
                    if (statusViewerViewModel == null) {
                        csz.A0x("statusViewerViewModel");
                        throw 0S4.createAndThrow();
                    }
                    String str23 = c2451LcI.A02;
                    NoteWithUserInfo noteWithUserInfoA06 = statusViewerViewModel.A06(str23);
                    if (noteWithUserInfoA06 != null) {
                        Note note2 = noteWithUserInfoA06.A00;
                        Set set = friendStatusViewerDelegate.A0V;
                        String str24 = c2451LcI.A02;
                        if (set.add(str24)) {
                            4ax r68 = friendStatusViewerDelegate.A0E;
                            if (r68 == null) {
                                AbstractC1600L6t.A1C();
                                throw 0S4.createAndThrow();
                            }
                            GDF gdf = friendStatusViewerDelegate.A0F;
                            if (gdf == null) {
                                csz.A0x("consumptionViewDataModel");
                                throw 0S4.createAndThrow();
                            }
                            8eU r69 = gdf.A03;
                            Integer num6 = 0Rv.A00;
                            UAF uaf = gdf.A04;
                            long j8 = note2.A05;
                            long jA0H = AbstractC1602L6v.A0H(gdf);
                            long j9 = note2.A07;
                            GDF gdf2 = friendStatusViewerDelegate.A0F;
                            if (gdf2 == null) {
                                csz.A0x("consumptionViewDataModel");
                                throw 0S4.createAndThrow();
                            }
                            2qm r115 = gdf2.A00();
                            boolean z16 = gdf2.A0B;
                            int i23 = gdf2.A00;
                            EnumC4073MAt enumC4073MAt = (EnumC4073MAt) friendStatusViewerDelegate.A0U.get(str24);
                            if (enumC4073MAt == null || (iOrdinal = enumC4073MAt.ordinal()) == -1) {
                                num2 = num6;
                            } else if (iOrdinal == 0) {
                                num2 = 0Rv.A01;
                            } else {
                                if (iOrdinal != 1) {
                                    throw 18k.A1A();
                                }
                                num2 = 0Rv.A0C;
                            }
                            r68.A0L(r69, uaf, r115, FriendStatusViewerDelegate.A00(friendStatusViewerDelegate, num2, str24), num6, i23, j8, jA0H, j9, z16, false);
                        }
                        friendStatusViewerDelegate.A0M = c2451LcI;
                        friendStatusViewerDelegate.A0D = note2;
                        friendStatusViewerDelegate.A0d = FriendStatusViewerDelegate.A0J(note2, friendStatusViewerDelegate);
                        StatusViewerBottomSheetFragment statusViewerBottomSheetFragment = friendStatusViewerDelegate.A0L;
                        if (statusViewerBottomSheetFragment != null && friendStatusViewerDelegate.A0O != null) {
                            if (!str23.equals(friendStatusViewerDelegate.A0S) || !friendStatusViewerDelegate.A0M()) {
                                FriendStatusViewerDelegate.A0B(note2, friendStatusViewerDelegate, statusViewerBottomSheetFragment);
                            }
                            FriendStatusViewerDelegate.A0F(friendStatusViewerDelegate, statusViewerBottomSheetFragment);
                        }
                    }
                }
                return Unit.INSTANCE;
            case 50:
                C2409LbW c2409LbW2 = (C2409LbW) obj;
                C4643MXr c4643MXr2 = (C4643MXr) obj9;
                csz.A0n(c2409LbW2);
                FriendStatusViewerDelegate friendStatusViewerDelegate2 = (FriendStatusViewerDelegate) this.A00;
                String str25 = c2409LbW2.A00;
                Note note3 = friendStatusViewerDelegate2.A0D;
                if (note3 == null) {
                    csz.A0x("note");
                    throw 0S4.createAndThrow();
                }
                FriendStatusViewerDelegate.A08(note3, c4643MXr2, friendStatusViewerDelegate2, new C5847MwW(note3, friendStatusViewerDelegate2, true, true), str25, "STATUS_SUGGESTED_REPLY");
                return Unit.INSTANCE;
            case 51:
                StatusElementModel statusElementModel2 = (StatusElementModel) obj9;
                csz.A0o(statusElementModel2);
                function2 = ((C3192Lp6) this.A00).A0D;
                M1M m1m = new M1M();
                m1m.A00 = statusElementModel2;
                obj7 = m1m;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function2.invoke(obj7);
                return Unit.INSTANCE;
            case 52:
                textInputView = (EditText) obj9;
                csz.A0q(obj, 0);
                csz.A0o(textInputView);
                r3 = new 1G5();
                Integer num7 = ((L9M) this.A00).A0K;
                if (num7 != null && (iIntValue = num7.intValue()) > -1) {
                    r3.element = new InputFilter.LengthFilter(iIntValue);
                    InputFilter[] filters = textInputView.getFilters();
                    csz.A0a(filters);
                    Object obj11 = r3.element;
                    int length = filters.length;
                    Object[] objArrCopyOf = Arrays.copyOf(filters, length + 1);
                    objArrCopyOf[length] = obj11;
                    textInputView.setFilters((InputFilter[]) objArrCopyOf);
                }
                InputFilter inputFilter = (InputFilter) r3.element;
                if (inputFilter != null && (charSequenceFilter = inputFilter.filter(textInputView.getText(), 0, textInputView.getText().length(), new SpannedString(""), 0, 0)) != null && !charSequenceFilter.equals(textInputView.getText())) {
                    textInputView.setText(charSequenceFilter);
                }
                i3 = 71;
                sl6 = new C1664L9f(r3, textInputView, i3);
                return new 2bA(sl6);
            case 53:
                View view6 = (View) obj9;
                csz.A0n(obj);
                csz.A0o(view6);
                View.OnFocusChangeListener onFocusChangeListener = view6.getOnFocusChangeListener();
                textInputView = onFocusChangeListener instanceof L9Q ? (L9Q) onFocusChangeListener : null;
                r3 = new 1G5();
                if (textInputView != null) {
                    L9M l9m = (L9M) this.A00;
                    if (l9m.A0O != null || l9m.A0P != null) {
                        ViewOnFocusChangeListenerC5444Mpz viewOnFocusChangeListenerC5444Mpz = new ViewOnFocusChangeListenerC5444Mpz(l9m, 3);
                        r3.element = viewOnFocusChangeListenerC5444Mpz;
                        textInputView.A00.add(viewOnFocusChangeListenerC5444Mpz);
                    }
                }
                i3 = 72;
                sl6 = new C1664L9f(r3, textInputView, i3);
                return new 2bA(sl6);
            case 54:
                TextView textView4 = (TextView) obj9;
                csz.A0n(obj);
                csz.A0o(textView4);
                L9M l9m2 = (L9M) this.A00;
                textView4.setOnEditorActionListener(l9m2.A02 != null ? new C5466MqL(l9m2, 2) : C5470MqP.A00);
                i2 = 115;
                sl6 = new L7B(i2);
                return new 2bA(sl6);
            case 55:
                textInputView = (TextView) obj9;
                csz.A0n(obj);
                csz.A0o(textInputView);
                r3 = new 1G5();
                fum fumVar3 = ((L9M) this.A00).A0R;
                if (fumVar3 != null) {
                    r3.element = new C5411MpS(fumVar3);
                    InputFilter[] filters2 = textInputView.getFilters();
                    csz.A0a(filters2);
                    Object obj12 = r3.element;
                    int length2 = filters2.length;
                    Object[] objArrCopyOf2 = Arrays.copyOf(filters2, length2 + 1);
                    objArrCopyOf2[length2] = obj12;
                    textInputView.setFilters((InputFilter[]) objArrCopyOf2);
                }
                i3 = 73;
                sl6 = new C1664L9f(r3, textInputView, i3);
                return new 2bA(sl6);
            case 56:
                csz.A0n(obj);
                csz.A0o(obj9);
                i = 6;
                obj5 = obj9;
                sl6 = new L7G(obj5, i);
                return new 2bA(sl6);
            case 57:
                TextView textView5 = (TextView) obj9;
                csz.A0n(obj);
                csz.A0o(textView5);
                L9P l9p = (L9P) this.A00;
                CharSequence charSequence = l9p.A04;
                if (charSequence != null) {
                    textView5.setText(charSequence);
                    l9p.A04 = null;
                }
                i2 = 119;
                sl6 = new L7B(i2);
                return new 2bA(sl6);
            case 58:
                textInputView = (TextInputView) obj9;
                csz.A0n(obj);
                csz.A0o(textInputView);
                r3 = (L9P) this.A00;
                r3.A00 = textInputView.getKeyListener();
                02y r70 = r3.A06;
                Editable text = textInputView.getText();
                if (r70 != null) {
                    if (text != null) {
                        int iMin = Math.min(AbstractC1602L6v.A0D(r70), text.length());
                        textInputView.setSelection(Math.min(AbstractC1602L6v.A0E(r70), iMin), iMin);
                    }
                } else if (text != null) {
                    textInputView.setSelection(text.length());
                }
                if (!textInputView.isFocused() && L9H.A04(textInputView) && L9H.A03(textInputView)) {
                    L9H.A00(TextUtils.TruncateAt.END, r3, textInputView);
                }
                i3 = 76;
                sl6 = new C1664L9f(r3, textInputView, i3);
                return new 2bA(sl6);
            case 59:
                TextView textView6 = (TextView) obj9;
                csz.A0n(obj);
                csz.A0o(textView6);
                L9S l9s = ((L9M) this.A00).A06;
                if (l9s != null) {
                    textView6.setShadowLayer(l9s.A02, l9s.A00, l9s.A01, l9s.A03);
                }
                i2 = 124;
                sl6 = new L7B(i2);
                return new 2bA(sl6);
            case 60:
                Boolean bool2 = (Boolean) obj9;
                C4342MLn c4342MLn = (C4342MLn) this.A00;
                Dhi.A1G(bool2 != null ? bool2.booleanValue() : c4342MLn.A0B, c4342MLn.A06);
                return Unit.INSTANCE;
            case 61:
                Boolean bool3 = (Boolean) obj9;
                C4342MLn c4342MLn2 = (C4342MLn) this.A00;
                if (!c4342MLn2.A09 || (bool = c4342MLn2.A02) == null || bool.equals(bool3)) {
                    if (bool3 != null && c4342MLn2.A09) {
                        c4342MLn2.A09 = false;
                    }
                    5Jf r71 = c4342MLn2.A04;
                    if (r71 != null) {
                        r71.AUe((CancellationException) null);
                    }
                    c4342MLn2.A04 = null;
                    Yoq yoq3 = c4342MLn2.A05;
                    if (bool3 != null) {
                        zBooleanValue = bool3.booleanValue();
                    } else {
                        Boolean bool4 = c4342MLn2.A02;
                        zBooleanValue = bool4 != null ? bool4.booleanValue() : c4342MLn2.A0A;
                    }
                    Dhi.A1E(yoq3, (Object) null, zBooleanValue);
                    c4342MLn2.A01 = bool3;
                    4de.A00.A03("SessionAudioStateProvider", 002.A0N("rsys bot audio state update: ", bool3), (Throwable) null);
                }
                return Unit.INSTANCE;
            case 62:
                AbstractCollection abstractCollection = (AbstractCollection) obj9;
                if (abstractCollection != null) {
                    Iterator it4 = abstractCollection.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next = it4.next();
                            String str26 = ((CallParticipant) next).userId;
                            if (str26 == null || "0".equals(str26)) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    CallParticipant callParticipant = (CallParticipant) next;
                    if (callParticipant != null) {
                        String str27 = callParticipant.userId;
                        UserProfile userProfile = callParticipant.userProfile;
                        String str28 = userProfile != null ? userProfile.name : null;
                        if (str27 != null) {
                            Yoq yoq4 = ((MLW) this.A00).A02;
                            1xd r72 = new 1xd();
                            r72.A00 = str27;
                            r72.A01 = str28;
                            AbstractC1602L6v.A1P(yoq4, r72);
                        }
                    }
                }
                return Unit.INSTANCE;
            case 63:
                String str29 = (String) obj;
                String str30 = (String) obj9;
                if (str29 != null) {
                    Yoq yoq5 = ((MLW) this.A00).A03;
                    1xd r73 = new 1xd();
                    r73.A00 = str29;
                    r73.A01 = str30;
                    AbstractC1602L6v.A1P(yoq5, r73);
                }
                return Unit.INSTANCE;
            case 64:
                if (18n.A1U(obj9)) {
                    ConnectFunnel.CProxy.markPoint(((C4675MYx) this.A00).A03, 24, (Long) null);
                }
                return Unit.INSTANCE;
            case 65:
                ((MetaAiRsysSdkRealTimeSession) this.A00).A0e.Fpa(obj9);
                return Unit.INSTANCE;
            case 66:
                long j10 = ((2Zc) obj9).A00;
                C3048Lmm c3048Lmm = (C3048Lmm) this.A00;
                1X4 r116 = c3048Lmm.A05;
                List list4 = c3048Lmm.A02;
                MigColorScheme migColorScheme8 = c3048Lmm.A01;
                int i24 = c3048Lmm.A00;
                boolean z17 = c3048Lmm.A06;
                fum fumVar4 = c3048Lmm.A04;
                Function1 function5 = c3048Lmm.A03;
                int iA014 = 2Zc.A01(j10);
                18m.A1A(r116, list4, migColorScheme8);
                csz.A0i(fumVar4);
                csz.A0j(function5);
                c3362Lrq = new C3086LnO();
                c3362Lrq.A06 = r116;
                c3362Lrq.A03 = list4;
                c3362Lrq.A02 = migColorScheme8;
                c3362Lrq.A00 = i24;
                c3362Lrq.A07 = z17;
                c3362Lrq.A05 = fumVar4;
                c3362Lrq.A04 = function5;
                c3362Lrq.A01 = iA014;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3362Lrq;
            case 67:
                View view7 = (View) obj9;
                csz.A0n(obj);
                csz.A0o(view7);
                Drawable background = view7.getBackground();
                if (background == null) {
                    csz.A0t(background, "null cannot be cast to non-null type com.facebook.xapp.messaging.media.progress.MediaProgressIndicatorDrawable");
                    throw 0S4.createAndThrow();
                }
                L7E l7e = (L7E) background;
                l7e.A00 = new L7G(this.A00, 68);
                i = 69;
                obj5 = l7e;
                sl6 = new L7G(obj5, i);
                return new 2bA(sl6);
            case 68:
                C1631L7y c1631L7y = (C1631L7y) obj9;
                csz.A0n(obj);
                csz.A0o(c1631L7y);
                C1613L7g c1613L7g = (C1613L7g) this.A00;
                float[] fArr2 = c1613L7g.A02;
                csz.A0q(fArr2, 0);
                if (fArr2.length != 8) {
                    throw 001.A0Q("Check failed.");
                }
                c1631L7y.A02 = fArr2[0];
                c1631L7y.A03 = fArr2[2];
                c1631L7y.A01 = fArr2[4];
                c1631L7y.A00 = fArr2[6];
                C1631L7y.A00(c1631L7y);
                c1631L7y.invalidateSelf();
                c1631L7y.setColorFilter(c1613L7g.A01, PorterDuff.Mode.SRC_IN);
                float f4 = c1613L7g.A00;
                Paint paint = c1631L7y.A04;
                if (f4 != paint.getStrokeWidth()) {
                    paint.setStrokeWidth(f4);
                    C1631L7y.A00(c1631L7y);
                    c1631L7y.invalidateSelf();
                }
                i = 79;
                obj5 = c1631L7y;
                sl6 = new L7G(obj5, i);
                return new 2bA(sl6);
            case 69:
                LC9 lc9 = (LC9) obj9;
                C3668Lwo c3668Lwo = (C3668Lwo) A01(obj, lc9, this);
                lc9.A06(c3668Lwo.A02, c3668Lwo.A04, c3668Lwo.A05, c3668Lwo.A06, c3668Lwo.A00);
                i = 85;
                obj5 = lc9;
                sl6 = new L7G(obj5, i);
                return new 2bA(sl6);
            case 70:
                LC9 lc10 = (LC9) obj9;
                C3668Lwo c3668Lwo2 = (C3668Lwo) A01(obj, lc10, this);
                lc10.A07(c3668Lwo2.A03, c3668Lwo2.A07, c3668Lwo2.A08, c3668Lwo2.A09, c3668Lwo2.A0B, c3668Lwo2.A0A);
                sl6 = C1664L9f.A03(lc10, c3668Lwo2, 100);
                return new 2bA(sl6);
            case 71:
                Dhg.A1I(obj);
                float fA03 = 18k.A02(obj9);
                Resources resourcesA0A = 18l.A0A((Context) this.A00);
                if (Math.abs(fA03) > Float.MAX_VALUE || 0.0f > fA03 || fA03 > 1.0f) {
                    return null;
                }
                BigDecimal bigDecimal = C5221Mk0.A01;
                C5221Mk0 c5221Mk0 = new C5221Mk0(HA9.A01(resourcesA0A));
                BigDecimal bigDecimalMovePointRight = new BigDecimal(String.valueOf(fA03)).movePointRight(2);
                csz.A0a(bigDecimalMovePointRight);
                return c5221Mk0.A01(bigDecimalMovePointRight);
            case 72:
                AnimatableView animatableView = (AnimatableView) obj9;
                boolean zA1S5 = 18m.A1S(obj, animatableView);
                Drawable drawable2 = animatableView.getDrawable();
                if (drawable2 instanceof TransitionDrawable) {
                    Drawable drawable3 = ((LayerDrawable) drawable2).getDrawable(zA1S5 ? 1 : 0);
                    csz.A0p(drawable3);
                    MQT.A00(null, drawable3, drawable3.getIntrinsicWidth(), drawable3.getIntrinsicHeight()).isRecycled();
                }
                animatableView.A02(((C3678Lwy) this.A00).A00);
                animatableView.A00();
                sl6 = new Sl6(animatableView, 93);
                return new 2bA(sl6);
            case 73:
                E7B e7b = (E7B) obj;
                boolean zA1V4 = 001.A1V(obj9);
                csz.A0n(e7b);
                MutableState mutableState = (MutableState) this.A00;
                if (!zA1V4) {
                    if (csz.areEqual(mutableState.getValue(), e7b.A09)) {
                        str4 = null;
                    }
                    return Unit.INSTANCE;
                }
                str4 = e7b.A09;
                mutableState.Fpa(str4);
                return Unit.INSTANCE;
            case 74:
                LDD ldd = (LDD) ((C4012M8j) this.A00).A01.getValue();
                function1 = ldd.A02.A09;
                obj6 = ((C4827McJ) ldd.A0B.getValue()).A03;
                function1.invoke(obj6);
                return Unit.INSTANCE;
            case 75:
                String str31 = (String) obj;
                Dhg.A1I(obj9);
                csz.A0n(str31);
                ((M8V) this.A00).A0R(str31);
                return Unit.INSTANCE;
            case 76:
                String str32 = (String) obj;
                Dhg.A1I(obj9);
                csz.A0n(str32);
                ((M8V) this.A00).A0R(str32);
                return Unit.INSTANCE;
            case 77:
                NTQ ntq = C4004M8b.A01((Fragment) this.A00).A00;
                if (ntq != null) {
                    ntq.Dii();
                }
                return Unit.INSTANCE;
            case 78:
                NTQ ntq2 = C4004M8b.A01((Fragment) this.A00).A00;
                if (ntq2 != null) {
                    ntq2.Dij();
                }
                return Unit.INSTANCE;
            case 79:
            case 82:
            case 84:
            default:
                int iA015 = 001.A00(obj);
                C1739LCk c1739LCk = ((C3174Loo) this.A00).A07;
                if (iA015 >= 0) {
                    Yoq yoq6 = c1739LCk.A04;
                    do {
                        value8 = yoq6.getValue();
                    } while (!yoq6.AYl(value8, C5153Mhs.A00((C5153Mhs) value8, null, iA015, 0, 0, 0, 503, false)));
                    if (c1739LCk.A02.A04 == EnumC4098MBs.GRID_HORIZONTAL_SECTIONS && (m4q = (M4Q) QJb.A13(((C5153Mhs) c1739LCk.A05.getValue()).A07, iA015)) != null) {
                        C1739LCk.A00(c1739LCk, m4q.A03, null, false);
                    }
                }
                return Unit.INSTANCE;
            case 80:
                int iA016 = 001.A00(obj);
                int iA017 = 001.A00(obj9);
                C1739LCk c1739LCk2 = ((C3174Loo) this.A00).A07;
                if (iA016 >= 0) {
                    Yoq yoq7 = c1739LCk2.A04;
                    do {
                        value7 = yoq7.getValue();
                    } while (!yoq7.AYl(value7, C5153Mhs.A00((C5153Mhs) value7, null, 0, 0, iA016, iA017, 191, false)));
                }
                return Unit.INSTANCE;
            case 81:
                MYH myh = (MYH) obj;
                csz.A0n(myh);
                ((C3174Loo) this.A00).A0D.invoke(myh.A00, obj9, (Object) null);
                return Unit.INSTANCE;
            case 83:
                String str33 = (String) obj;
                int iA018 = 001.A00(obj9);
                csz.A0q(str33, 0);
                Yoq yoq8 = ((C3174Loo) this.A00).A07.A04;
                do {
                    value6 = yoq8.getValue();
                } while (!yoq8.AYl(value6, C5153Mhs.A00((C5153Mhs) value6, str33, 0, 0, 0, iA018, 127, false)));
                return Unit.INSTANCE;
            case 85:
                int iA019 = 001.A00(obj);
                C1737LCi c1737LCi = ((C3018LmI) this.A00).A03;
                if (iA019 >= 0) {
                    Yoq yoq9 = c1737LCi.A04;
                    do {
                        value5 = yoq9.getValue();
                        C4808Mc0 c4808Mc1 = (C4808Mc0) value5;
                        MEK mek = c4808Mc1.A02;
                        Yod yod2 = c4808Mc1.A04;
                        Yod yod3 = c4808Mc1.A03;
                        boolean z18 = c4808Mc1.A05;
                        1Rt r74 = c4808Mc1.A01;
                        18m.A1A(mek, yod2, yod3);
                        csz.A0i(r74);
                        c4808Mc0 = new C4808Mc0();
                        c4808Mc0.A02 = mek;
                        c4808Mc0.A04 = yod2;
                        c4808Mc0.A03 = yod3;
                        c4808Mc0.A00 = iA019;
                        c4808Mc0.A05 = z18;
                        c4808Mc0.A01 = r74;
                    } while (!AbstractC1600L6t.A1a(value5, c4808Mc0, yoq9));
                    M4Q m4q2 = (M4Q) QJb.A13(((C4808Mc0) c1737LCi.A05.getValue()).A04, iA019);
                    if (m4q2 != null) {
                        1G9.A07(new C6441NGm(c1737LCi, m4q2.A03, null, null, 2), ViewModelKt.getViewModelScope(c1737LCi));
                    }
                }
                return Unit.INSTANCE;
            case 86:
                List list5 = (List) obj;
                fum fumVar5 = (fum) obj9;
                MetaAIPlaceDetailsRepository.A01(((C3126Lo2) A01(list5, fumVar5, this)).A00, null, list5, fumVar5);
                return Unit.INSTANCE;
            case 87:
                Fv3.A1Z((Function1) this.A00, 001.A00(obj9));
                return Unit.INSTANCE;
            case 88:
                M8L m8l = (M8L) this.A00;
                M8L.A04(m8l, m8l.A03);
                return Unit.INSTANCE;
            case 89:
                M8A m8a = (M8A) this.A00;
                ((CanvasCreationViewModel) m8a.A02.getValue()).A08(18m.A1a(m8a.A01));
                return Unit.INSTANCE;
            case 90:
                1PS r75 = (1PS) obj;
                C5110MhA c5110MhA = (C5110MhA) obj9;
                boolean zA1U3 = 18m.A1U(r75, c5110MhA);
                Object obj13 = this.A00;
                C6556NMe c6556NMeA02 = C6556NMe.A02(obj13, 49);
                C6556NMe c6556NMeA03 = C6556NMe.A02(obj13, 50);
                1Pz r76 = c5110MhA.A00;
                4zL r77 = r76.A00;
                if (r77 != null && r77.CJm() != null) {
                    3l2.A01(r75, r76, new NP6(UTJ.A00(r75, C1655L8w.A01(37), new FxY(c6556NMeA02, c6556NMeA03, 16), 0.0f), c5110MhA, 8388659, zA1U3 ? 1 : 0, zA1U3 ? 1 : 0, 1, zA1U3));
                }
                return Unit.INSTANCE;
            case 91:
                MCP mcp = (MCP) obj;
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = (FeedbackSuggestionPreviewState) obj9;
                csz.A0n(mcp);
                C1746LCy c1746LCy = ((C4022M8t) this.A00).A0A;
                String str34 = null;
                if (c1746LCy == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                if (feedbackSuggestionPreviewState == null || (feedbackMedia = feedbackSuggestionPreviewState.A00) == null) {
                    str3 = null;
                    if (feedbackSuggestionPreviewState != null) {
                    }
                    C5178MiL c5178MiL = c1746LCy.A05;
                    EnumC4237MHm enumC4237MHm = EnumC4237MHm.CREATE;
                    InterfaceC6738NTg interfaceC6738NTg = c5178MiL.A02;
                    ImagineCreateParams imagineCreateParams = c5178MiL.A01;
                    interfaceC6738NTg.ECy(enumC4237MHm, AbstractC5295Mlp.A00(imagineCreateParams.A07), imagineCreateParams.A0L);
                    C1746LCy.A0B(c1746LCy, mcp, str3, str34);
                    c1746LCy.A0W.Fpa(C5096Mgw.A00);
                    return Unit.INSTANCE;
                }
                str3 = feedbackMedia.A03;
                FeedbackMedia feedbackMedia2 = feedbackSuggestionPreviewState.A00;
                if (feedbackMedia2 != null) {
                    str34 = feedbackMedia2.A04;
                }
                C5178MiL c5178MiL2 = c1746LCy.A05;
                EnumC4237MHm enumC4237MHm2 = EnumC4237MHm.CREATE;
                InterfaceC6738NTg interfaceC6738NTg2 = c5178MiL2.A02;
                ImagineCreateParams imagineCreateParams2 = c5178MiL2.A01;
                interfaceC6738NTg2.ECy(enumC4237MHm2, AbstractC5295Mlp.A00(imagineCreateParams2.A07), imagineCreateParams2.A0L);
                C1746LCy.A0B(c1746LCy, mcp, str3, str34);
                c1746LCy.A0W.Fpa(C5096Mgw.A00);
                return Unit.INSTANCE;
            case 92:
                SpotlightItem spotlightItem = (SpotlightItem) obj;
                int iA0C = Dhh.A0C(obj9, spotlightItem);
                ImagineSuggestion imagineSuggestion = (ImagineSuggestion) QJb.A0x(spotlightItem.A02);
                function2 = ((C3110Lnm) this.A00).A05;
                boolean zA1W2 = 001.A1W(imagineSuggestion.A03, MC4.MEMU);
                N1s n1s = new N1s();
                n1s.A01 = zA1W2;
                n1s.A00 = iA0C;
                obj7 = n1s;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function2.invoke(obj7);
                return Unit.INSTANCE;
            case 93:
                ImagineGeneratedMedia imagineGeneratedMedia7 = (ImagineGeneratedMedia) obj;
                int iA0C2 = Dhh.A0C(obj9, imagineGeneratedMedia7);
                MGL mgl = imagineGeneratedMedia7.A01;
                function2 = ((C3475Ltf) this.A00).A0A;
                String str35 = imagineGeneratedMedia7.A0B;
                String str36 = imagineGeneratedMedia7.A0C;
                String str37 = imagineGeneratedMedia7.A0A;
                N2W n2w = new N2W();
                n2w.A01 = mgl;
                n2w.A00 = iA0C2;
                n2w.A03 = str35;
                n2w.A04 = str36;
                n2w.A02 = str37;
                obj7 = n2w;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function2.invoke(obj7);
                return Unit.INSTANCE;
            case 94:
                csz.A0n(obj);
                ((C3319Lr9) this.A00).A01.invoke(obj, obj9);
                return Unit.INSTANCE;
            case 95:
                AbstractC4684MZl abstractC4684MZl = (AbstractC4684MZl) obj;
                Bitmap bitmap = (Bitmap) obj9;
                csz.A0n(abstractC4684MZl);
                csz.A0o(bitmap);
                if ((abstractC4684MZl instanceof C3935M5a) && (c5127MhR2 = ((C3935M5a) abstractC4684MZl).A01) != null && (imagineGeneratedMedia6 = c5127MhR2.A01) != null) {
                    String str38 = imagineGeneratedMedia6.A08;
                    function2 = ((C3465LtV) this.A00).A07;
                    N2M n2m = new N2M();
                    n2m.A01 = str38;
                    n2m.A00 = bitmap;
                    obj7 = n2m;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    function2.invoke(obj7);
                }
                return Unit.INSTANCE;
            case 96:
                AbstractC4684MZl abstractC4684MZl2 = (AbstractC4684MZl) obj;
                csz.A0n(abstractC4684MZl2);
                csz.A0o(obj9);
                String str39 = null;
                if ((abstractC4684MZl2 instanceof C3935M5a) && (c5127MhR = ((C3935M5a) abstractC4684MZl2).A01) != null && (imagineGeneratedMedia5 = c5127MhR.A01) != null) {
                    str39 = imagineGeneratedMedia5.A08;
                }
                LD1 ld1 = ((C2707LhH) this.A00).A01;
                if (str39 != null) {
                    ld1.A05.A04.A00.put(str39, obj9);
                }
                return Unit.INSTANCE;
            case 97:
                SpotlightItem spotlightItem2 = (SpotlightItem) obj;
                int iA0C3 = Dhh.A0C(obj9, spotlightItem2);
                ImagineSuggestion imagineSuggestion2 = (ImagineSuggestion) QJb.A0x(spotlightItem2.A02);
                function2 = ((C3055Lmt) this.A00).A05;
                MC4 mc4 = imagineSuggestion2.A03;
                boolean zA1W3 = 001.A1W(mc4, MC4.MEMU);
                boolean z19 = imagineSuggestion2.A0E;
                String strValueOf = String.valueOf(imagineSuggestion2.A0A);
                csz.A0g(mc4);
                N2V n2v = new N2V();
                n2v.A03 = zA1W3;
                n2v.A00 = iA0C3;
                n2v.A04 = z19;
                n2v.A01 = mc4;
                n2v.A02 = strValueOf;
                obj7 = n2v;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                function2.invoke(obj7);
                return Unit.INSTANCE;
            case 98:
                C3944M5j c3944M5j = (C3944M5j) obj;
                List list6 = (List) obj9;
                Yoq yoq10 = ((C1745LCx) A01(c3944M5j, list6, this)).A0F;
                ImagineGeneratedMedia imagineGeneratedMedia8 = c3944M5j.A04;
                String str40 = c3944M5j.A05;
                boolean z20 = c3944M5j.A09;
                boolean z21 = c3944M5j.A08;
                AbstractC4271MIu abstractC4271MIu2 = c3944M5j.A02;
                NRJ nrj2 = c3944M5j.A01;
                NRK nrk = c3944M5j.A03;
                boolean z22 = c3944M5j.A07;
                float f5 = c3944M5j.A00;
                boolean z23 = c3944M5j.A0A;
                csz.A0h(abstractC4271MIu2);
                csz.A0i(nrj2);
                Dhh.A1I(yoq10, new C3944M5j(nrj2, abstractC4271MIu2, nrk, imagineGeneratedMedia8, str40, list6, f5, z20, z21, z22, z23));
                return Unit.INSTANCE;
            case 99:
                C3944M5j c3944M5j2 = (C3944M5j) obj;
                boolean zA1V5 = 001.A1V(obj9);
                csz.A0n(c3944M5j2);
                C1745LCx c1745LCx = (C1745LCx) this.A00;
                if (!c1745LCx.A0L || c1745LCx.A0M || C1745LCx.A06(c1745LCx)) {
                    if (zA1V5) {
                        NRF nrf = c1745LCx.A01;
                        if (nrf != null) {
                            C6086N1k.A00((C6086N1k) nrf, "ask_for_edit_click");
                        }
                        abstractC4271MIu = C3938M5d.A00;
                    } else {
                        abstractC4271MIu = C3937M5c.A00;
                    }
                    ImagineGeneratedMedia imagineGeneratedMedia9 = c3944M5j2.A04;
                    String str41 = c3944M5j2.A05;
                    boolean z24 = c3944M5j2.A09;
                    boolean z25 = c3944M5j2.A08;
                    NRJ nrj3 = c3944M5j2.A01;
                    NRK nrk2 = c3944M5j2.A03;
                    boolean z26 = c3944M5j2.A07;
                    float f6 = c3944M5j2.A00;
                    boolean z27 = c3944M5j2.A0A;
                    List list7 = c3944M5j2.A06;
                    csz.A0i(nrj3);
                    C3944M5j c3944M5j3 = new C3944M5j(nrj3, abstractC4271MIu, nrk2, imagineGeneratedMedia9, str41, list7, f6, z24, z25, z26, z27);
                    if (c3944M5j3.A02 instanceof C3937M5c) {
                        C1745LCx.A02(c1745LCx, null, null);
                    }
                    Dhg.A1K(c1745LCx.A0F, (Object) null, c3944M5j3);
                    c1745LCx.A0E.G16(abstractC4271MIu);
                }
                return Unit.INSTANCE;
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                AbstractC1601L6u.A0q((M8J) this.A00).A07();
                return Unit.INSTANCE;
            case 101:
                C4007M8e c4007M8e = (C4007M8e) this.A00;
                ImagineGeneratedMedia imagineGeneratedMedia10 = c4007M8e.A01;
                if (imagineGeneratedMedia10 != null) {
                    0V3 r78 = c4007M8e.A0C;
                    String str42 = AbstractC1600L6t.A0m(r78).A0B;
                    ImagineEditRepository imagineEditRepository = (ImagineEditRepository) c4007M8e.A0F.getValue();
                    String str43 = imagineGeneratedMedia10.A08;
                    Bitmap bitmapA00 = imagineEditRepository.A03.A00(str43);
                    String strA06 = bitmapA00 != null ? AbstractC5322MmR.A06(imagineEditRepository.A00, bitmapA00, str43) : null;
                    String str44 = imagineGeneratedMedia10.A06;
                    PromptParams promptParams = AbstractC1600L6t.A0m(r78).A07;
                    String str45 = promptParams != null ? promptParams.A00 : null;
                    if (strA06 == null) {
                        strA06 = imagineGeneratedMedia10.A0G;
                    }
                    String str46 = imagineGeneratedMedia10.A0G;
                    String str47 = imagineGeneratedMedia10.A09;
                    String str48 = imagineGeneratedMedia10.A0C;
                    String str49 = imagineGeneratedMedia10.A0D;
                    MCF mcf3 = imagineGeneratedMedia10.A00;
                    02y r79 = imagineGeneratedMedia10.A0K;
                    int iA0E = AbstractC1602L6v.A0E(r79);
                    int iA0D = AbstractC1602L6v.A0D(r79);
                    MGL mgl2 = imagineGeneratedMedia10.A01;
                    String str50 = imagineGeneratedMedia10.A0F;
                    String str51 = imagineGeneratedMedia10.A0H;
                    PromptSummaryData promptSummaryData = imagineGeneratedMedia10.A02;
                    SuggestionsPromptMetadata suggestionsPromptMetadata = imagineGeneratedMedia10.A04;
                    List listSingletonList = Collections.singletonList(new C4842McZ(mcf3, mgl2, promptSummaryData, suggestionsPromptMetadata != null ? suggestionsPromptMetadata.A00() : null, str43, strA06, str46, str47, str48, str49, str42, str50, str51, str45, str44, iA0E, iA0D, true, false));
                    C4367MMt c4367MMt = new C4367MMt();
                    c4367MMt.A00 = listSingletonList;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    boolean z28 = AbstractC1600L6t.A0m(r78).A0H;
                    Function1 function6 = c4007M8e.A05;
                    if (function6 == null) {
                        csz.A0x("onResult");
                        throw 0S4.createAndThrow();
                    }
                    AbstractC1601L6u.A1X(function6, c4367MMt);
                    if (!z28) {
                        c4007M8e.A0O(null);
                    }
                }
                return Unit.INSTANCE;
            case 102:
                C5106Mh6 c5106Mh6 = (C5106Mh6) obj9;
                ?? A1Q = 18m.A1Q(obj, c5106Mh6);
                List list8 = c5106Mh6.A01;
                if (!list8.isEmpty()) {
                    int i25 = c5106Mh6.A00;
                    boolean zA0p = 002.A0p(i25);
                    boolean zA1S6 = ANS.A1S(i25, AbstractC1600L6t.A0C(list8, A1Q == true ? 1 : 0));
                    ImagineGeneratedMedia imagineGeneratedMedia11 = null;
                    if (i25 < 0 || i25 >= list8.size()) {
                        c5140Mhf = null;
                        if (i25 < 0) {
                            imagineGeneratedMedia = null;
                        }
                        imagineError = ((C5140Mhf) QJb.A0z(list8)).A01;
                        if (imagineError == null) {
                            c1744LCw = (C1744LCw) this.A00;
                            z4 = !c1744LCw.A04.A0K || zA0p || (((C5106Mh6) c1744LCw.A03.A05.getValue()).A01.size() > A1Q && i25 != 0);
                            if (i25 == 0) {
                                z5 = true;
                                if (i25 != 0) {
                                    switch (c1744LCw.A04.A02.A03.intValue()) {
                                        case 4:
                                        case 5:
                                            z6 = false;
                                            break;
                                        default:
                                            z6 = true;
                                            break;
                                    }
                                } else {
                                    z6 = true;
                                }
                            } else {
                                z5 = false;
                                if (MTB.A00(c1744LCw.A04) != MHN.UPLOADED) {
                                    switch (c1744LCw.A04.A02.A03.intValue()) {
                                        case 4:
                                        case 5:
                                            z6 = false;
                                            break;
                                        default:
                                            z6 = true;
                                            break;
                                    }
                                } else {
                                    z5 = true;
                                    if (i25 != 0) {
                                        switch (c1744LCw.A04.A02.A03.intValue()) {
                                            case 4:
                                            case 5:
                                                z6 = false;
                                                break;
                                            default:
                                                z6 = true;
                                                break;
                                        }
                                    } else {
                                        z6 = true;
                                    }
                                }
                            }
                            r5 = c1744LCw.A0J;
                            if (r5 == null && r5.Dta() == A1Q) {
                                num = 0Rv.A01;
                            } else {
                                if (c5140Mhf != null) {
                                    nrx = c5140Mhf.A00;
                                } else {
                                    nrx = null;
                                }
                                if (nrx instanceof N4Q) {
                                    num = 0Rv.A0C;
                                } else if (nrx instanceof N4R) {
                                    num = 0Rv.A01;
                                } else if (nrx instanceof N4P) {
                                    num = 0Rv.A00;
                                } else {
                                    num = null;
                                }
                            }
                            if (c5140Mhf != null) {
                                nrx2 = c5140Mhf.A00;
                            } else {
                                nrx2 = null;
                            }
                            if (nrx2 instanceof N4P) {
                                N4P n4p = (N4P) c5140Mhf.A00;
                                c1744LCw.A02.A07 = n4p.A00;
                                list2 = n4p.A01;
                            } else {
                                list2 = QJa.A00;
                            }
                            r6 = c1744LCw.A0J;
                            if (r6 == null && r6.Dta() == A1Q) {
                                nrj = N2E.A00;
                            } else {
                                nrj = N2F.A00;
                            }
                            if (c5140Mhf != null || (imagineGeneratedMedia4 = c5140Mhf.A02) == null) {
                                mcf = null;
                            } else {
                                mcf = imagineGeneratedMedia4.A00;
                            }
                            if (mcf == MCF.IMAGE) {
                                if (c5140Mhf != null || (imagineGeneratedMedia3 = c5140Mhf.A02) == null) {
                                    mcf2 = null;
                                } else {
                                    mcf2 = imagineGeneratedMedia3.A00;
                                }
                                z7 = mcf2 == MCF.VIDEO;
                            }
                            yoq = c1744LCw.A0N;
                            do {
                                value4 = yoq.getValue();
                                c5317MmK = (C5317MmK) value4;
                                list3 = list2;
                                if (list2.isEmpty()) {
                                    list3 = c5317MmK.A08;
                                }
                                if ((list3 instanceof Collection) || !list3.isEmpty()) {
                                    it = list3.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            c4429MPe = (C4429MPe) it.next();
                                            if (c4429MPe.A01 != c5317MmK.A05 && csz.areEqual(c4429MPe.A03, c5317MmK.A07)) {
                                                z8 = true;
                                            }
                                        } else {
                                            z8 = false;
                                        }
                                    }
                                } else {
                                    z8 = false;
                                }
                                c4429MPe2 = (C4429MPe) QJb.A0y(list3);
                                if (c5140Mhf != null) {
                                    imagineGeneratedMedia2 = c5140Mhf.A02;
                                } else {
                                    imagineGeneratedMedia2 = null;
                                }
                                if (z8) {
                                    str2 = c5317MmK.A07;
                                    enumC4208MGa = c5317MmK.A05;
                                } else if (c4429MPe2 != null) {
                                    str2 = c4429MPe2.A03;
                                    enumC4208MGa = c4429MPe2.A01;
                                } else {
                                    str2 = null;
                                    enumC4208MGa = null;
                                }
                            } while (!yoq.AYl(value4, C5317MmK.A01(nrj, null, c5317MmK, imagineGeneratedMedia2, imagineGeneratedMedia, enumC4208MGa, num, str2, list3, null, 0.0f, 3966728, false, zA0p, zA1S6, z4, z5, z6, z7)));
                            fum fumVar6 = c1744LCw.A0H;
                            if (c5140Mhf != null) {
                                imagineGeneratedMedia11 = c5140Mhf.A02;
                                z9 = c5140Mhf.A05;
                            } else {
                                z9 = false;
                            }
                            fumVar6.invoke(imagineGeneratedMedia11, Boolean.valueOf(z9));
                        } else {
                            if (imagineError instanceof ImagineError.Unknown) {
                                ImagineError.Unknown unknown = (ImagineError.Unknown) imagineError;
                                str = unknown.A00;
                                z3 = unknown.A01;
                            } else {
                                str = null;
                                z3 = true;
                            }
                            c1744LCw = (C1744LCw) this.A00;
                            c6558NMgA02 = C6558NMg.A02(c1744LCw, 24);
                            if (!z3) {
                                c6558NMgA02 = null;
                            }
                            c1744LCw.A05.A01(new C5108Mh8(str, c6558NMgA02));
                            c1744LCw.A03.A06();
                        }
                        if (i25 == 0) {
                            z5 = true;
                            if (i25 != 0) {
                                switch (c1744LCw.A04.A02.A03.intValue()) {
                                    case 4:
                                    case 5:
                                        z6 = false;
                                        break;
                                    default:
                                        z6 = true;
                                        break;
                                }
                            } else {
                                z6 = true;
                            }
                        } else {
                            z5 = false;
                            if (MTB.A00(c1744LCw.A04) != MHN.UPLOADED) {
                                switch (c1744LCw.A04.A02.A03.intValue()) {
                                    case 4:
                                    case 5:
                                        z6 = false;
                                        break;
                                    default:
                                        z6 = true;
                                        break;
                                }
                            } else {
                                z5 = true;
                                if (i25 != 0) {
                                    switch (c1744LCw.A04.A02.A03.intValue()) {
                                        case 4:
                                        case 5:
                                            z6 = false;
                                            break;
                                        default:
                                            z6 = true;
                                            break;
                                    }
                                } else {
                                    z6 = true;
                                }
                            }
                        }
                        r5 = c1744LCw.A0J;
                        if (r5 == null) {
                            if (c5140Mhf != null) {
                                nrx = c5140Mhf.A00;
                            } else {
                                nrx = null;
                            }
                            if (nrx instanceof N4Q) {
                                num = 0Rv.A0C;
                            } else if (nrx instanceof N4R) {
                                num = 0Rv.A01;
                            } else if (nrx instanceof N4P) {
                                num = 0Rv.A00;
                            } else {
                                num = null;
                            }
                        } else {
                            if (c5140Mhf != null) {
                                nrx = c5140Mhf.A00;
                            } else {
                                nrx = null;
                            }
                            if (nrx instanceof N4Q) {
                                num = 0Rv.A0C;
                            } else if (nrx instanceof N4R) {
                                num = 0Rv.A01;
                            } else if (nrx instanceof N4P) {
                                num = 0Rv.A00;
                            } else {
                                num = null;
                            }
                        }
                        if (c5140Mhf != null) {
                            nrx2 = c5140Mhf.A00;
                        } else {
                            nrx2 = null;
                        }
                        if (nrx2 instanceof N4P) {
                            N4P n4p2 = (N4P) c5140Mhf.A00;
                            c1744LCw.A02.A07 = n4p2.A00;
                            list2 = n4p2.A01;
                        } else {
                            list2 = QJa.A00;
                        }
                        r6 = c1744LCw.A0J;
                        if (r6 == null) {
                            nrj = N2F.A00;
                        } else {
                            nrj = N2F.A00;
                        }
                        if (c5140Mhf != null) {
                            mcf = null;
                        } else {
                            mcf = null;
                        }
                        if (mcf == MCF.IMAGE) {
                            if (c5140Mhf != null) {
                                mcf2 = null;
                            } else {
                                mcf2 = null;
                            }
                            if (mcf2 == MCF.VIDEO) {
                            }
                        }
                        yoq = c1744LCw.A0N;
                        do {
                            value4 = yoq.getValue();
                            c5317MmK = (C5317MmK) value4;
                            list3 = list2;
                            if (list2.isEmpty()) {
                                list3 = c5317MmK.A08;
                            }
                            if (list3 instanceof Collection) {
                                it = list3.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        c4429MPe = (C4429MPe) it.next();
                                        if (c4429MPe.A01 != c5317MmK.A05) {
                                        }
                                    } else {
                                        z8 = false;
                                    }
                                }
                            } else {
                                it = list3.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        c4429MPe = (C4429MPe) it.next();
                                        if (c4429MPe.A01 != c5317MmK.A05) {
                                        }
                                    } else {
                                        z8 = false;
                                    }
                                }
                            }
                            c4429MPe2 = (C4429MPe) QJb.A0y(list3);
                            if (c5140Mhf != null) {
                                imagineGeneratedMedia2 = c5140Mhf.A02;
                            } else {
                                imagineGeneratedMedia2 = null;
                            }
                            if (z8) {
                                str2 = c5317MmK.A07;
                                enumC4208MGa = c5317MmK.A05;
                            } else if (c4429MPe2 != null) {
                                str2 = c4429MPe2.A03;
                                enumC4208MGa = c4429MPe2.A01;
                            } else {
                                str2 = null;
                                enumC4208MGa = null;
                            }
                        } while (!yoq.AYl(value4, C5317MmK.A01(nrj, null, c5317MmK, imagineGeneratedMedia2, imagineGeneratedMedia, enumC4208MGa, num, str2, list3, null, 0.0f, 3966728, false, zA0p, zA1S6, z4, z5, z6, z7)));
                        fum fumVar7 = c1744LCw.A0H;
                        if (c5140Mhf != null) {
                            imagineGeneratedMedia11 = c5140Mhf.A02;
                            z9 = c5140Mhf.A05;
                        } else {
                            z9 = false;
                        }
                        fumVar7.invoke(imagineGeneratedMedia11, Boolean.valueOf(z9));
                    } else {
                        c5140Mhf = (C5140Mhf) list8.get(i25);
                    }
                    if (i25 < list8.size()) {
                        imagineGeneratedMedia = ((C5140Mhf) list8.get(i25)).A03;
                    } else {
                        imagineGeneratedMedia = null;
                    }
                    imagineError = ((C5140Mhf) QJb.A0z(list8)).A01;
                    if (imagineError == null) {
                        c1744LCw = (C1744LCw) this.A00;
                        if (c1744LCw.A04.A0K) {
                        }
                        if (i25 == 0) {
                            z5 = true;
                            if (i25 != 0) {
                                switch (c1744LCw.A04.A02.A03.intValue()) {
                                    case 4:
                                    case 5:
                                        z6 = false;
                                        break;
                                    default:
                                        z6 = true;
                                        break;
                                }
                            } else {
                                z6 = true;
                            }
                        } else {
                            z5 = false;
                            if (MTB.A00(c1744LCw.A04) != MHN.UPLOADED) {
                                switch (c1744LCw.A04.A02.A03.intValue()) {
                                    case 4:
                                    case 5:
                                        z6 = false;
                                        break;
                                    default:
                                        z6 = true;
                                        break;
                                }
                            } else {
                                z5 = true;
                                if (i25 != 0) {
                                    switch (c1744LCw.A04.A02.A03.intValue()) {
                                        case 4:
                                        case 5:
                                            z6 = false;
                                            break;
                                        default:
                                            z6 = true;
                                            break;
                                    }
                                } else {
                                    z6 = true;
                                }
                            }
                        }
                        r5 = c1744LCw.A0J;
                        if (r5 == null) {
                            if (c5140Mhf != null) {
                                nrx = c5140Mhf.A00;
                            } else {
                                nrx = null;
                            }
                            if (nrx instanceof N4Q) {
                                num = 0Rv.A0C;
                            } else if (nrx instanceof N4R) {
                                num = 0Rv.A01;
                            } else if (nrx instanceof N4P) {
                                num = 0Rv.A00;
                            } else {
                                num = null;
                            }
                        } else {
                            if (c5140Mhf != null) {
                                nrx = c5140Mhf.A00;
                            } else {
                                nrx = null;
                            }
                            if (nrx instanceof N4Q) {
                                num = 0Rv.A0C;
                            } else if (nrx instanceof N4R) {
                                num = 0Rv.A01;
                            } else if (nrx instanceof N4P) {
                                num = 0Rv.A00;
                            } else {
                                num = null;
                            }
                        }
                        if (c5140Mhf != null) {
                            nrx2 = c5140Mhf.A00;
                        } else {
                            nrx2 = null;
                        }
                        if (nrx2 instanceof N4P) {
                            N4P n4p3 = (N4P) c5140Mhf.A00;
                            c1744LCw.A02.A07 = n4p3.A00;
                            list2 = n4p3.A01;
                        } else {
                            list2 = QJa.A00;
                        }
                        r6 = c1744LCw.A0J;
                        if (r6 == null) {
                            nrj = N2F.A00;
                        } else {
                            nrj = N2F.A00;
                        }
                        if (c5140Mhf != null) {
                            mcf = null;
                        } else {
                            mcf = null;
                        }
                        if (mcf == MCF.IMAGE) {
                            if (c5140Mhf != null) {
                                mcf2 = null;
                            } else {
                                mcf2 = null;
                            }
                            if (mcf2 == MCF.VIDEO) {
                            }
                        }
                        yoq = c1744LCw.A0N;
                        do {
                            value4 = yoq.getValue();
                            c5317MmK = (C5317MmK) value4;
                            list3 = list2;
                            if (list2.isEmpty()) {
                                list3 = c5317MmK.A08;
                            }
                            if (list3 instanceof Collection) {
                                it = list3.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        c4429MPe = (C4429MPe) it.next();
                                        if (c4429MPe.A01 != c5317MmK.A05) {
                                        }
                                    } else {
                                        z8 = false;
                                    }
                                }
                            } else {
                                it = list3.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        c4429MPe = (C4429MPe) it.next();
                                        if (c4429MPe.A01 != c5317MmK.A05) {
                                        }
                                    } else {
                                        z8 = false;
                                    }
                                }
                            }
                            c4429MPe2 = (C4429MPe) QJb.A0y(list3);
                            if (c5140Mhf != null) {
                                imagineGeneratedMedia2 = c5140Mhf.A02;
                            } else {
                                imagineGeneratedMedia2 = null;
                            }
                            if (z8) {
                                str2 = c5317MmK.A07;
                                enumC4208MGa = c5317MmK.A05;
                            } else if (c4429MPe2 != null) {
                                str2 = c4429MPe2.A03;
                                enumC4208MGa = c4429MPe2.A01;
                            } else {
                                str2 = null;
                                enumC4208MGa = null;
                            }
                        } while (!yoq.AYl(value4, C5317MmK.A01(nrj, null, c5317MmK, imagineGeneratedMedia2, imagineGeneratedMedia, enumC4208MGa, num, str2, list3, null, 0.0f, 3966728, false, zA0p, zA1S6, z4, z5, z6, z7)));
                        fum fumVar8 = c1744LCw.A0H;
                        if (c5140Mhf != null) {
                            imagineGeneratedMedia11 = c5140Mhf.A02;
                            z9 = c5140Mhf.A05;
                        } else {
                            z9 = false;
                        }
                        fumVar8.invoke(imagineGeneratedMedia11, Boolean.valueOf(z9));
                    } else {
                        if (imagineError instanceof ImagineError.Unknown) {
                            ImagineError.Unknown unknown2 = (ImagineError.Unknown) imagineError;
                            str = unknown2.A00;
                            z3 = unknown2.A01;
                        } else {
                            str = null;
                            z3 = true;
                        }
                        c1744LCw = (C1744LCw) this.A00;
                        c6558NMgA02 = C6558NMg.A02(c1744LCw, 24);
                        if (!z3) {
                            c6558NMgA02 = null;
                        }
                        c1744LCw.A05.A01(new C5108Mh8(str, c6558NMgA02));
                        c1744LCw.A03.A06();
                    }
                    if (i25 == 0) {
                        z5 = true;
                        if (i25 != 0) {
                            switch (c1744LCw.A04.A02.A03.intValue()) {
                                case 4:
                                case 5:
                                    z6 = false;
                                    break;
                                default:
                                    z6 = true;
                                    break;
                            }
                        } else {
                            z6 = true;
                        }
                    } else {
                        z5 = false;
                        if (MTB.A00(c1744LCw.A04) != MHN.UPLOADED) {
                            switch (c1744LCw.A04.A02.A03.intValue()) {
                                case 4:
                                case 5:
                                    z6 = false;
                                    break;
                                default:
                                    z6 = true;
                                    break;
                            }
                        } else {
                            z5 = true;
                            if (i25 != 0) {
                                switch (c1744LCw.A04.A02.A03.intValue()) {
                                    case 4:
                                    case 5:
                                        z6 = false;
                                        break;
                                    default:
                                        z6 = true;
                                        break;
                                }
                            } else {
                                z6 = true;
                            }
                        }
                    }
                    r5 = c1744LCw.A0J;
                    if (r5 == null) {
                        if (c5140Mhf != null) {
                            nrx = c5140Mhf.A00;
                        } else {
                            nrx = null;
                        }
                        if (nrx instanceof N4Q) {
                            num = 0Rv.A0C;
                        } else if (nrx instanceof N4R) {
                            num = 0Rv.A01;
                        } else if (nrx instanceof N4P) {
                            num = 0Rv.A00;
                        } else {
                            num = null;
                        }
                    } else {
                        if (c5140Mhf != null) {
                            nrx = c5140Mhf.A00;
                        } else {
                            nrx = null;
                        }
                        if (nrx instanceof N4Q) {
                            num = 0Rv.A0C;
                        } else if (nrx instanceof N4R) {
                            num = 0Rv.A01;
                        } else if (nrx instanceof N4P) {
                            num = 0Rv.A00;
                        } else {
                            num = null;
                        }
                    }
                    if (c5140Mhf != null) {
                        nrx2 = c5140Mhf.A00;
                    } else {
                        nrx2 = null;
                    }
                    if (nrx2 instanceof N4P) {
                        N4P n4p4 = (N4P) c5140Mhf.A00;
                        c1744LCw.A02.A07 = n4p4.A00;
                        list2 = n4p4.A01;
                    } else {
                        list2 = QJa.A00;
                    }
                    r6 = c1744LCw.A0J;
                    if (r6 == null) {
                        nrj = N2F.A00;
                    } else {
                        nrj = N2F.A00;
                    }
                    if (c5140Mhf != null) {
                        mcf = null;
                    } else {
                        mcf = null;
                    }
                    if (mcf == MCF.IMAGE) {
                        if (c5140Mhf != null) {
                            mcf2 = null;
                        } else {
                            mcf2 = null;
                        }
                        if (mcf2 == MCF.VIDEO) {
                        }
                    }
                    yoq = c1744LCw.A0N;
                    do {
                        value4 = yoq.getValue();
                        c5317MmK = (C5317MmK) value4;
                        list3 = list2;
                        if (list2.isEmpty()) {
                            list3 = c5317MmK.A08;
                        }
                        if (list3 instanceof Collection) {
                            it = list3.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    c4429MPe = (C4429MPe) it.next();
                                    if (c4429MPe.A01 != c5317MmK.A05) {
                                    }
                                } else {
                                    z8 = false;
                                }
                            }
                        } else {
                            it = list3.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    c4429MPe = (C4429MPe) it.next();
                                    if (c4429MPe.A01 != c5317MmK.A05) {
                                    }
                                } else {
                                    z8 = false;
                                }
                            }
                        }
                        c4429MPe2 = (C4429MPe) QJb.A0y(list3);
                        if (c5140Mhf != null) {
                            imagineGeneratedMedia2 = c5140Mhf.A02;
                        } else {
                            imagineGeneratedMedia2 = null;
                        }
                        if (z8) {
                            str2 = c5317MmK.A07;
                            enumC4208MGa = c5317MmK.A05;
                        } else if (c4429MPe2 != null) {
                            str2 = c4429MPe2.A03;
                            enumC4208MGa = c4429MPe2.A01;
                        } else {
                            str2 = null;
                            enumC4208MGa = null;
                        }
                    } while (!yoq.AYl(value4, C5317MmK.A01(nrj, null, c5317MmK, imagineGeneratedMedia2, imagineGeneratedMedia, enumC4208MGa, num, str2, list3, null, 0.0f, 3966728, false, zA0p, zA1S6, z4, z5, z6, z7)));
                    fum fumVar9 = c1744LCw.A0H;
                    if (c5140Mhf != null) {
                        imagineGeneratedMedia11 = c5140Mhf.A02;
                        z9 = c5140Mhf.A05;
                    } else {
                        z9 = false;
                    }
                    fumVar9.invoke(imagineGeneratedMedia11, Boolean.valueOf(z9));
                }
                return Unit.INSTANCE;
            case 103:
                AbstractC1601L6u.A0r((M89) this.A00).A0G(new M6G(true, QJa.A00));
                return Unit.INSTANCE;
            case 104:
                ((C4696Ma3) this.A00).A03.invoke(new M6G(true, QJa.A00));
                return Unit.INSTANCE;
            case 105:
                function1 = ((C4696Ma3) this.A00).A03;
                AbstractC4951MeL.A01(C6138N3m.A00, function1);
                obj6 = M6P.A00;
                function1.invoke(obj6);
                return Unit.INSTANCE;
            case 106:
                1xS r80 = (1xS) obj9;
                boolean zA1U4 = 18m.A1U(obj, r80);
                C4430MPf c4430MPf = (C4430MPf) r80.A01;
                if (c4430MPf == null) {
                    1Rt r81 = 2H1.A0W(2QL.A05(2H1.A08(1Rt.A02, 100.0f)), 1S9.A06(C3389LsH.A06));
                    ArrayList arrayListA0z7 = 001.A0z();
                    int i26 = r80.A00;
                    1S9 r117 = Fv5.A0m();
                    Float fValueOf3 = Float.valueOf(100.0f);
                    arrayListA0z7.add(new C3432Lsy(null, r117, null, null, null, fValueOf3, fValueOf3, 0Rv.A00, i26));
                    return new 2IP(r81, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, zA1U4);
                }
                long j11 = C3362Lrq.A05;
                int i27 = r80.A00;
                C3389LsH c3389LsH = (C3389LsH) this.A00;
                long j12 = C3389LsH.A08;
                Function1 function7 = c3389LsH.A03;
                fum fumVar10 = c3389LsH.A04;
                1Rt r83 = Fv6.A0X(1Rt.A02, C3389LsH.A06);
                csz.A0f(function7);
                csz.A0g(fumVar10);
                c3362Lrq = new C3362Lrq();
                c3362Lrq.A02 = c4430MPf;
                c3362Lrq.A00 = i27;
                c3362Lrq.A03 = function7;
                c3362Lrq.A04 = fumVar10;
                c3362Lrq.A01 = r83;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3362Lrq;
            case 107:
                4HW.A1R(this.A00);
                return Unit.INSTANCE;
            case 108:
                MC6 mc6 = (MC6) obj;
                int iA0C4 = Dhh.A0C(obj9, mc6);
                C3584LvR c3584LvR = (C3584LvR) this.A00;
                long j13 = C3584LvR.A02;
                C5318MmN c5318MmN = c3584LvR.A01.A04;
                if (c5318MmN != null) {
                    String strA0k = Dhi.A0k(mc6);
                    String strValueOf2 = String.valueOf(iA0C4);
                    java.util.Map mapA00 = C5318MmN.A00(c5318MmN);
                    mapA00.put("button_name", strA0k);
                    mapA00.put("tile_index", strValueOf2);
                    C5318MmN.A04(c5318MmN, "action_tile_impression");
                }
                return Unit.INSTANCE;
            case 109:
                M8M m8m = (M8M) this.A00;
                boolean zA07 = M8M.A07(m8m);
                c1743LCtA0s = AbstractC1601L6u.A0s(m8m);
                if (zA07) {
                    c1743LCtA0s.A06();
                } else {
                    MZ0 mz0 = c1743LCtA0s.A09;
                    Yoq yoq11 = mz0.A0C;
                    AbstractC4264MIn abstractC4264MIn = AbstractC1600L6t.A0n(yoq11).A03;
                    if ((abstractC4264MIn instanceof M4s) && abstractC4264MIn != null) {
                        C5318MmN c5318MmN2 = mz0.A01;
                        if (c5318MmN2 != null) {
                            C5318MmN.A00(c5318MmN2).put("button_name", "add_me");
                            C5318MmN.A04(c5318MmN2, "feature_done_tap");
                        }
                        do {
                            value3 = yoq11.getValue();
                        } while (!yoq11.AYl(value3, C5344Mmo.A00(null, C3928M4t.A00, null, null, MC5.LANDING, null, (C5344Mmo) value3, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, -10485793, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                        function0 = mz0.A09;
                        function0.invoke();
                    }
                }
                return Unit.INSTANCE;
            case 110:
                c1743LCtA0s = AbstractC1601L6u.A0s((M8M) this.A00);
                c1743LCtA0s.A05();
                return Unit.INSTANCE;
            case 111:
                M8M m8m2 = (M8M) this.A00;
                boolean zA08 = M8M.A07(m8m2);
                c1743LCtA0s = AbstractC1601L6u.A0s(m8m2);
                if (zA08) {
                    c1743LCtA0s.A06();
                } else {
                    C5084Mgi c5084Mgi = c1743LCtA0s.A0A;
                    Yoq yoq12 = c5084Mgi.A0K;
                    if (AbstractC1600L6t.A0n(yoq12).A0C != null) {
                        C5318MmN c5318MmN3 = c5084Mgi.A05;
                        if (c5318MmN3 != null) {
                            C5318MmN.A00(c5318MmN3).put("button_name", "face_swap");
                            C5318MmN.A04(c5318MmN3, "feature_done_tap");
                        }
                        do {
                            value2 = yoq12.getValue();
                        } while (!yoq12.AYl(value2, C5344Mmo.A00(null, null, null, null, MC5.LANDING, null, (C5344Mmo) value2, null, null, null, null, null, null, null, null, null, null, QJa.A00, null, 0, 0, -991952929, 15, false, false, false, false, false, false, false, false, false, false, false, false)));
                        function0 = c5084Mgi.A0F;
                        function0.invoke();
                    }
                }
                return Unit.INSTANCE;
            case 112:
                c1743LCtA0s = AbstractC1601L6u.A0s((M8M) this.A00);
                c1743LCtA0s.A06();
                return Unit.INSTANCE;
            case 113:
                M8M m8m3 = (M8M) this.A00;
                boolean zA09 = M8M.A07(m8m3);
                c1743LCtA0s = AbstractC1601L6u.A0s(m8m3);
                if (zA09) {
                    c1743LCtA0s.A06();
                } else {
                    c1743LCtA0s.A05();
                }
                return Unit.INSTANCE;
            case 114:
                ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) ((M8K) this.A00).A06.getValue();
                if (((C5339Mmj) imagineVideoViewModel.A0R.getValue()).A0h) {
                    Yoq yoq13 = imagineVideoViewModel.A0P;
                    do {
                        value = yoq13.getValue();
                    } while (!yoq13.AYl(value, C5339Mmj.A00(null, null, null, (C5339Mmj) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -65537, 8191, 0L, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false)));
                    ImagineVideoViewModel.A0A(imagineVideoViewModel);
                    NTH nth = imagineVideoViewModel.A0D;
                    Integer num8 = 0Rv.A0u;
                    ImagineVideoParams imagineVideoParams = imagineVideoViewModel.A0G;
                    String str52 = imagineVideoParams.A09;
                    nth.EBT(num8, 0Rv.A0j, str52, null, str52, null, null, "ImagineVideoViewModel", MTU.A00(imagineVideoParams), imagineVideoParams.A0C, ImagineVideoViewModel.A02(imagineVideoViewModel, null), false, true);
                } else {
                    0sS.A0F("ImagineVideoViewModel", "Ignoring click on disabled next button");
                }
                return Unit.INSTANCE;
            case 115:
                M8K m8k = (M8K) this.A00;
                ((ImagineVideoViewModel) m8k.A06.getValue()).A0M(C6558NMg.A02(m8k, 161));
                return Unit.INSTANCE;
            case 116:
                AbstractC1601L6u.A1V(this.A00);
                return Unit.INSTANCE;
            case 117:
                Fragment fragment = ((Fragment) A01(obj, obj9, this)).mParentFragment;
                if ((fragment instanceof C4015M8m) && (c4015M8m = (C4015M8m) fragment) != null && c4015M8m.isAdded() && ((Fragment) c4015M8m).mView != null) {
                    C4015M8m.A03(c4015M8m);
                    LDQ ldq = c4015M8m.A01;
                    if (ldq == null) {
                        csz.A0x("feedbackViewModel");
                        throw 0S4.createAndThrow();
                    }
                    ldq.A06(0Rv.A00, null, C6571NMt.A02(obj, obj9, c4015M8m, 127));
                }
                return Unit.INSTANCE;
            case 118:
                C3523LuS c3523LuS = (C3523LuS) A01(obj, obj9, this);
                long j14 = C3523LuS.A05;
                fumVar = c3523LuS.A04;
                if (fumVar != null) {
                    fumVar.invoke(obj, obj9);
                }
                return Unit.INSTANCE;
        }
    }
}
