package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.threading.chats.data.MetaAiFolderGraphQLRepository;
import com.facebook.messaging.closefriendsfeed.badging.CloseFriendsFeedBadgeDataSource;
import com.facebook.messaging.friending.immersiveprofile.viewmodel.ImmersiveProfileViewModel;
import com.facebook.messaging.highlightstab.xsharelibraries.creation.loader.HTMomentCardMetadataGraphQLFetcher;
import com.facebook.messaging.montage.data.music.repository.MessengerMusicListDataRepositoryImpl;
import com.facebook.messaging.qrcode.ui.UserQrCodeViewModel;
import com.facebook.messaging.wellbeing.spectra.contacts.graphql.SpectraConnectedContactFetcher;
import com.facebook.presence.note.graphql.customaudience.GraphQLNotesCustomAudienceMutator;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.presence.note.ui.consumption.reactions.NotePromptResponseReactionsManager;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeH extends 5zr {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeH(Object obj, 5Bx r2, int i) {
        super(r2);
        this.$t = i;
        this.A03 = obj;
    }

    public static void A00(Object obj, KeH keH) {
        keH.A02 = obj;
        keH.A00 |= Integer.MIN_VALUE;
    }

    public static void A01(KeH keH, int i) {
        keH.A01 = null;
        keH.A00 = i;
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.$t;
        A00(obj, this);
        switch (i) {
            case 0:
                return MetaAiFolderGraphQLRepository.A06((MetaAiFolderGraphQLRepository) this.A03, (String) null, this);
            case TonePalette.NEUTRAL /* 1 */:
                return ((CloseFriendsFeedBadgeDataSource) this.A03).A01((FbUserSession) null, (Integer) null, (String) null, this);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return ImmersiveProfileViewModel.A01((Context) null, (FbUserSession) null, (ImmersiveProfileViewModel) this.A03, (String) null, this);
            case 3:
                return ((HTMomentCardMetadataGraphQLFetcher) this.A03).A00((FbUserSession) null, (String) null, this);
            case 4:
                return ((MessengerMusicListDataRepositoryImpl) this.A03).A00((Context) null, (FbUserSession) null, (String) null, this, (String[]) null);
            case 5:
                return ((UserQrCodeViewModel) this.A03).A02(this);
            case 6:
                return ((SpectraConnectedContactFetcher) this.A03).A00((FbUserSession) null, (String) null, this);
            case 7:
                return ((GraphQLNotesCustomAudienceMutator) this.A03).A00((NotesAudienceListType) null, (ImmutableList) null, this);
            default:
                return ((NotePromptResponseReactionsManager) this.A03).A00((String) null, this);
        }
    }
}
