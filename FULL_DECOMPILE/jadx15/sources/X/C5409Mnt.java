package X;

import android.app.PendingIntent;
import android.graphics.PointF;
import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextUtils;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.pairingmanager.api.SimplePairedStateData;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.vision.barcode.Barcode$DriverLicense;
import com.google.android.gms.vision.barcode.Barcode$GeoPoint;
import com.google.android.gms.vision.barcode.Barcode$PersonName;
import com.google.android.gms.vision.barcode.Barcode$Phone;
import com.google.android.gms.vision.barcode.Barcode$Sms;
import com.google.android.gms.vision.barcode.Barcode$UrlBookmark;
import com.google.android.gms.vision.barcode.Barcode$WiFi;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.vision.face.internal.client.zza;
import com.google.android.gms.vision.face.internal.client.zzf;
import com.google.android.gms.wearable.internal.zzas;
import com.google.android.gms.wearable.internal.zzb;
import com.google.android.gms.wearable.internal.zzbj;
import com.google.android.gms.wearable.internal.zzbu;
import com.google.android.gms.wearable.internal.zzcj;
import com.google.android.gms.wearable.internal.zzcl;
import com.google.android.gms.wearable.internal.zzgp;
import com.google.android.gms.wearable.internal.zzhf;
import com.google.android.gms.wearable.internal.zzhg;
import com.google.android.gms.wearable.internal.zzhu;
import com.google.android.gms.wearable.internal.zzk;
import com.google.android.gms.wearable.internal.zzn;
import com.google.android.play.core.review.ReviewInfo;
import com.google.firebase.iid.zzm;
import com.instagram.common.clips.model.ClipsMask;
import com.meta.arenafoa.feedback.models.ArenaFeedback;
import com.meta.arenafoa.market.models.ArenaCategoryRef;
import com.meta.arenafoa.market.models.ArenaEvent;
import com.meta.arenafoa.market.models.ArenaEventKind$Ugc;
import com.meta.arenafoa.market.models.ArenaMarket;
import com.meta.arenafoa.market.models.ArenaMarketGroup;
import com.meta.arenafoa.market.models.ArenaMarketGroupSelectorContent;
import com.meta.arenafoa.market.models.ArenaMarketGroupSelectorMarket;
import com.meta.arenafoa.market.models.ArenaMarketOutcome;
import com.meta.arenafoa.market.models.ArenaSocialPost;
import com.meta.arenafoa.marketgroupselector.models.ArenaMarketGroupSelection;
import com.meta.arenafoa.marketgroupselector.models.ArenaMarketGroupSelector;
import com.meta.arenafoa.marketgroupselector.models.ArenaMarketGroupSelectorChoice;
import com.meta.arenafoa.marketgroupselector.models.ArenaMarketGroupSelectorDimension;
import com.meta.arenafoa.marketgroupselector.models.ArenaMarketGroupSelectorOption;
import com.meta.arenafoa.models.ArenaFriendPosition;
import com.meta.arenafoa.models.ArenaUserIdentity;
import com.meta.arenafoa.reactions.model.ArenaEmojiReactionCount;
import com.meta.arenafoa.reactions.model.ArenaEmojiReactionState;
import com.meta.arenafoa.takes.model.ArenaAttachedPhoto;
import com.meta.arenafoa.takes.model.ArenaGifAttachment;
import com.meta.arenafoa.takes.model.ArenaTake;
import com.meta.arenafoa.takes.model.ArenaTakeAuthorRep;
import com.meta.arenafoa.takes.model.ArenaTakeMarketContext;
import com.meta.arenafoa.takes.model.ArenaTakeOutcomePreview;
import com.meta.arenafoa.takes.model.ArenaTakePositionTotals;
import com.meta.arenafoa.takes.model.ArenaTakeTicket;
import com.meta.arenafoa.takes.model.ArenaTakeTrade;
import com.meta.arenafoa.upvotes.ArenaUpvoteState;
import com.meta.connectivity.baseconnectivity.interfaces.data.CustomDeviceInfo;
import com.meta.connectivity.baseconnectivity.interfaces.data.DeviceRecord;
import com.meta.flytrap.attachment.model.AttachmentCounter;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaSource;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaType;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult;
import com.meta.flytrap.attachment.model.BugReportUploadPriority;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import com.meta.foa.cds.CdsOpenScreenConfig;
import com.meta.foa.screens.EmptyArgs;
import com.meta.genai.provenance.model.C2PAMetadata;
import com.meta.genai.provenance.model.IPTCMetadata;
import com.meta.genai.provenance.model.ProvenanceMetadata;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import com.meta.metaai.demos.MetaAIButtonDemoArgs;
import com.meta.metaai.demos.UnifiedResponsePlaygroundDemoArgs;
import com.meta.metaai.imagine.cameraroll.model.CanvasCameraRollParams;
import com.meta.metaai.imagine.creation.model.EntrypointContextParams;
import com.meta.metaai.imagine.creation.model.ImagineCanvasImage;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.creation.model.MEmuClientInteractionParams;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.creation.model.StoryPromptMetadata;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.feedback.model.FeedbackBadResultParams;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditE2eeAttachment;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.model.PopoverParams;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.presets.ImaginePresetsIntentsArgs;
import com.meta.metaai.imagine.service.model.CreatorAttribution;
import com.meta.metaai.imagine.service.model.EditSuggestionResponse;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mnt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5409Mnt implements Parcelable.Creator {
    public final int $t;

    public C5409Mnt(int i) {
        this.$t = i;
    }

    public static float A00(Parcel parcel, int i) {
        2fU.A0A(parcel, i);
        return parcel.readFloat();
    }

    public static int A01(Parcel parcel, int i) {
        2fU.A0A(parcel, i);
        return parcel.readInt();
    }

    public static C5409Mnt A02(int i) {
        return new C5409Mnt(i);
    }

    public static String A03(Parcel parcel, String str, int i, int i2, int i3) {
        if (i == i2) {
            return 2fU.A05(parcel, i3);
        }
        2fU.A09(parcel, i3);
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:978:0x1d9b A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        ProvenanceMetadata barcode$DriverLicense;
        Integer num;
        Integer num2;
        ArrayList arrayListA10;
        Integer num3;
        ArrayList arrayListA11;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        Integer num8;
        Integer num9;
        LinkedHashMap linkedHashMapA0m;
        Integer num10;
        Integer num11;
        Integer num12;
        switch (this.$t) {
            case 0:
                int iA00 = 2fU.A00(parcel);
                String strA05 = null;
                String strA06 = null;
                String strA07 = null;
                String strA08 = null;
                String strA09 = null;
                String strA010 = null;
                String strA011 = null;
                String strA012 = null;
                String strA013 = null;
                String strA014 = null;
                String strA015 = null;
                String strA016 = null;
                String strA017 = null;
                String strA018 = null;
                while (parcel.dataPosition() < iA00) {
                    int i = parcel.readInt();
                    switch ((char) i) {
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            strA05 = 2fU.A05(parcel, i);
                            break;
                        case 3:
                            strA06 = 2fU.A05(parcel, i);
                            break;
                        case 4:
                            strA07 = 2fU.A05(parcel, i);
                            break;
                        case 5:
                            strA08 = 2fU.A05(parcel, i);
                            break;
                        case 6:
                            strA09 = 2fU.A05(parcel, i);
                            break;
                        case 7:
                            strA010 = 2fU.A05(parcel, i);
                            break;
                        case '\b':
                            strA011 = 2fU.A05(parcel, i);
                            break;
                        case '\t':
                            strA012 = 2fU.A05(parcel, i);
                            break;
                        case '\n':
                            strA013 = 2fU.A05(parcel, i);
                            break;
                        case 11:
                            strA014 = 2fU.A05(parcel, i);
                            break;
                        case '\f':
                            strA015 = 2fU.A05(parcel, i);
                            break;
                        case '\r':
                            strA016 = 2fU.A05(parcel, i);
                            break;
                        case 14:
                            strA017 = 2fU.A05(parcel, i);
                            break;
                        case 15:
                            strA018 = 2fU.A05(parcel, i);
                            break;
                        default:
                            2fU.A09(parcel, i);
                            break;
                    }
                }
                2fU.A08(parcel, iA00);
                barcode$DriverLicense = new Barcode$DriverLicense();
                barcode$DriverLicense.A05 = strA05;
                barcode$DriverLicense.A07 = strA06;
                barcode$DriverLicense.A0D = strA07;
                barcode$DriverLicense.A0B = strA08;
                barcode$DriverLicense.A08 = strA09;
                barcode$DriverLicense.A02 = strA010;
                barcode$DriverLicense.A00 = strA011;
                barcode$DriverLicense.A01 = strA012;
                barcode$DriverLicense.A03 = strA013;
                barcode$DriverLicense.A0C = strA014;
                barcode$DriverLicense.A09 = strA015;
                barcode$DriverLicense.A06 = strA016;
                barcode$DriverLicense.A04 = strA017;
                barcode$DriverLicense.A0A = strA018;
                synchronized (0BR.A00) {
                }
                return barcode$DriverLicense;
            case TonePalette.NEUTRAL /* 1 */:
                int iA01 = 2fU.A00(parcel);
                String strA019 = null;
                String strA020 = null;
                String strA021 = null;
                String strA022 = null;
                String strA023 = null;
                String strA024 = null;
                String strA025 = null;
                while (parcel.dataPosition() < iA01) {
                    int i2 = parcel.readInt();
                    switch ((char) i2) {
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            strA019 = 2fU.A05(parcel, i2);
                            break;
                        case 3:
                            strA020 = 2fU.A05(parcel, i2);
                            break;
                        case 4:
                            strA021 = 2fU.A05(parcel, i2);
                            break;
                        case 5:
                            strA022 = 2fU.A05(parcel, i2);
                            break;
                        case 6:
                            strA023 = 2fU.A05(parcel, i2);
                            break;
                        case 7:
                            strA024 = 2fU.A05(parcel, i2);
                            break;
                        case '\b':
                            strA025 = 2fU.A05(parcel, i2);
                            break;
                        default:
                            2fU.A09(parcel, i2);
                            break;
                    }
                }
                2fU.A08(parcel, iA01);
                barcode$DriverLicense = new Barcode$PersonName();
                barcode$DriverLicense.A01 = strA019;
                barcode$DriverLicense.A05 = strA020;
                barcode$DriverLicense.A04 = strA021;
                barcode$DriverLicense.A00 = strA022;
                barcode$DriverLicense.A03 = strA023;
                barcode$DriverLicense.A02 = strA024;
                barcode$DriverLicense.A06 = strA025;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                int iA02 = 2fU.A00(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < iA02) {
                    int i3 = parcel.readInt();
                    char c = (char) i3;
                    if (c == 2) {
                        2fU.A0B(parcel, i3);
                        d = parcel.readDouble();
                    } else if (c != 3) {
                        2fU.A09(parcel, i3);
                    } else {
                        2fU.A0B(parcel, i3);
                        d2 = parcel.readDouble();
                    }
                }
                2fU.A08(parcel, iA02);
                barcode$DriverLicense = new Barcode$GeoPoint();
                barcode$DriverLicense.A00 = d;
                barcode$DriverLicense.A01 = d2;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 3:
                int iA03 = 2fU.A00(parcel);
                String strA026 = null;
                String strA03 = null;
                while (parcel.dataPosition() < iA03) {
                    int i4 = parcel.readInt();
                    char c2 = (char) i4;
                    if (c2 != 2) {
                        strA03 = A03(parcel, strA03, c2, 3, i4);
                    } else {
                        strA026 = 2fU.A05(parcel, i4);
                    }
                }
                2fU.A08(parcel, iA03);
                barcode$DriverLicense = new Barcode$Sms();
                barcode$DriverLicense.A00 = strA026;
                barcode$DriverLicense.A01 = strA03;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 4:
                int iA04 = 2fU.A00(parcel);
                int iA05 = 0;
                String strA04 = null;
                while (parcel.dataPosition() < iA04) {
                    int i5 = parcel.readInt();
                    char c3 = (char) i5;
                    if (c3 != 2) {
                        strA04 = A03(parcel, strA04, c3, 3, i5);
                    } else {
                        iA05 = A01(parcel, i5);
                    }
                }
                2fU.A08(parcel, iA04);
                barcode$DriverLicense = new Barcode$Phone();
                barcode$DriverLicense.A00 = iA05;
                barcode$DriverLicense.A01 = strA04;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 5:
                int iA06 = 2fU.A00(parcel);
                String strA027 = null;
                String strA028 = null;
                int i6 = 0;
                while (parcel.dataPosition() < iA06) {
                    int i7 = parcel.readInt();
                    char c4 = (char) i7;
                    if (c4 == 2) {
                        strA027 = 2fU.A05(parcel, i7);
                    } else if (c4 == 3) {
                        strA028 = 2fU.A05(parcel, i7);
                    } else if (c4 != 4) {
                        2fU.A09(parcel, i7);
                    } else {
                        2fU.A0D(parcel, i7, 4);
                        i6 = parcel.readInt();
                    }
                }
                2fU.A08(parcel, iA06);
                barcode$DriverLicense = new Barcode$WiFi();
                barcode$DriverLicense.A02 = strA027;
                barcode$DriverLicense.A01 = strA028;
                barcode$DriverLicense.A00 = i6;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 6:
                int iA07 = 2fU.A00(parcel);
                String strA029 = null;
                String strA030 = null;
                while (parcel.dataPosition() < iA07) {
                    int i8 = parcel.readInt();
                    char c5 = (char) i8;
                    if (c5 != 2) {
                        strA030 = A03(parcel, strA030, c5, 3, i8);
                    } else {
                        strA029 = 2fU.A05(parcel, i8);
                    }
                }
                2fU.A08(parcel, iA07);
                barcode$DriverLicense = new Barcode$UrlBookmark();
                barcode$DriverLicense.A00 = strA029;
                barcode$DriverLicense.A01 = strA030;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 7:
                int iA08 = 2fU.A00(parcel);
                PointF[] pointFArr = null;
                int iA09 = 0;
                while (parcel.dataPosition() < iA08) {
                    int i9 = parcel.readInt();
                    char c6 = (char) i9;
                    if (c6 == 2) {
                        pointFArr = (PointF[]) 2fU.A0H(parcel, PointF.CREATOR, i9);
                    } else if (c6 != 3) {
                        2fU.A09(parcel, i9);
                    } else {
                        iA09 = A01(parcel, i9);
                    }
                }
                2fU.A08(parcel, iA08);
                barcode$DriverLicense = new zza();
                barcode$DriverLicense.A01 = pointFArr;
                barcode$DriverLicense.A00 = iA09;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 8:
                int iA010 = 2fU.A00(parcel);
                LandmarkParcel[] landmarkParcelArr = null;
                zza[] zzaVarArr = null;
                int iA011 = 0;
                int iA012 = 0;
                float fA00 = 0.0f;
                float fA01 = 0.0f;
                float fA02 = 0.0f;
                float fA03 = 0.0f;
                float fA04 = Float.MAX_VALUE;
                float fA05 = Float.MAX_VALUE;
                float fA06 = Float.MAX_VALUE;
                float fA07 = 0.0f;
                float fA08 = 0.0f;
                float fA09 = 0.0f;
                float fA010 = -1.0f;
                while (parcel.dataPosition() < iA010) {
                    int i10 = parcel.readInt();
                    switch ((char) i10) {
                        case TonePalette.NEUTRAL /* 1 */:
                            iA011 = A01(parcel, i10);
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            iA012 = A01(parcel, i10);
                            break;
                        case 3:
                            fA00 = A00(parcel, i10);
                            break;
                        case 4:
                            fA01 = A00(parcel, i10);
                            break;
                        case 5:
                            fA02 = A00(parcel, i10);
                            break;
                        case 6:
                            fA03 = A00(parcel, i10);
                            break;
                        case 7:
                            fA04 = A00(parcel, i10);
                            break;
                        case '\b':
                            fA05 = A00(parcel, i10);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) 2fU.A0H(parcel, LandmarkParcel.CREATOR, i10);
                            break;
                        case '\n':
                            fA07 = A00(parcel, i10);
                            break;
                        case 11:
                            fA08 = A00(parcel, i10);
                            break;
                        case '\f':
                            fA09 = A00(parcel, i10);
                            break;
                        case '\r':
                            zzaVarArr = (zza[]) 2fU.A0H(parcel, zza.CREATOR, i10);
                            break;
                        case 14:
                            fA06 = A00(parcel, i10);
                            break;
                        case 15:
                            fA010 = A00(parcel, i10);
                            break;
                        default:
                            2fU.A09(parcel, i10);
                            break;
                    }
                }
                2fU.A08(parcel, iA010);
                barcode$DriverLicense = new FaceParcel();
                barcode$DriverLicense.A0C = iA011;
                barcode$DriverLicense.A0B = iA012;
                barcode$DriverLicense.A00 = fA00;
                barcode$DriverLicense.A01 = fA01;
                barcode$DriverLicense.A02 = fA02;
                barcode$DriverLicense.A03 = fA03;
                barcode$DriverLicense.A04 = fA04;
                barcode$DriverLicense.A05 = fA05;
                barcode$DriverLicense.A06 = fA06;
                barcode$DriverLicense.A0D = landmarkParcelArr;
                barcode$DriverLicense.A07 = fA07;
                barcode$DriverLicense.A08 = fA08;
                barcode$DriverLicense.A09 = fA09;
                barcode$DriverLicense.A0E = zzaVarArr;
                barcode$DriverLicense.A0A = fA010;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 9:
                int iA013 = 2fU.A00(parcel);
                int iA014 = 0;
                int iA015 = 0;
                int iA016 = 0;
                boolean zA0E = false;
                boolean zA0E2 = false;
                float fA011 = -1.0f;
                while (parcel.dataPosition() < iA013) {
                    int i11 = parcel.readInt();
                    switch ((char) i11) {
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            iA014 = A01(parcel, i11);
                            break;
                        case 3:
                            iA015 = A01(parcel, i11);
                            break;
                        case 4:
                            iA016 = A01(parcel, i11);
                            break;
                        case 5:
                            zA0E = 2fU.A0E(parcel, i11);
                            break;
                        case 6:
                            zA0E2 = 2fU.A0E(parcel, i11);
                            break;
                        case 7:
                            fA011 = A00(parcel, i11);
                            break;
                        default:
                            2fU.A09(parcel, i11);
                            break;
                    }
                }
                2fU.A08(parcel, iA013);
                barcode$DriverLicense = new zzf();
                barcode$DriverLicense.A01 = iA014;
                barcode$DriverLicense.A02 = iA015;
                barcode$DriverLicense.A03 = iA016;
                barcode$DriverLicense.A04 = zA0E;
                barcode$DriverLicense.A05 = zA0E2;
                barcode$DriverLicense.A00 = fA011;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 10:
                int iA017 = 2fU.A00(parcel);
                int iA018 = 0;
                int i12 = 0;
                float fA012 = 0.0f;
                float f = 0.0f;
                while (parcel.dataPosition() < iA017) {
                    int i13 = parcel.readInt();
                    char c7 = (char) i13;
                    if (c7 == 1) {
                        iA018 = A01(parcel, i13);
                    } else if (c7 == 2) {
                        fA012 = A00(parcel, i13);
                    } else if (c7 == 3) {
                        2fU.A0D(parcel, i13, 4);
                        f = parcel.readFloat();
                    } else if (c7 != 4) {
                        2fU.A09(parcel, i13);
                    } else {
                        2fU.A0D(parcel, i13, 4);
                        i12 = parcel.readInt();
                    }
                }
                2fU.A08(parcel, iA017);
                barcode$DriverLicense = new LandmarkParcel(iA018, fA012, f, i12);
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 11:
                int iA019 = 2fU.A00(parcel);
                String strA031 = null;
                ArrayList arrayListA07 = null;
                while (parcel.dataPosition() < iA019) {
                    int i14 = parcel.readInt();
                    char c8 = (char) i14;
                    if (c8 == 2) {
                        strA031 = 2fU.A05(parcel, i14);
                    } else if (c8 != 3) {
                        2fU.A09(parcel, i14);
                    } else {
                        arrayListA07 = 2fU.A07(parcel, zzhg.CREATOR, i14);
                    }
                }
                2fU.A08(parcel, iA019);
                barcode$DriverLicense = new zzas();
                barcode$DriverLicense.A00 = strA031;
                barcode$DriverLicense.A01 = arrayListA07;
                1Zx.A02(strA031);
                1Zx.A02(arrayListA07);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 12:
                int iA020 = 2fU.A00(parcel);
                int i15 = 0;
                zzbu zzbuVar = null;
                int i16 = 0;
                int i17 = 0;
                while (parcel.dataPosition() < iA020) {
                    int i18 = parcel.readInt();
                    char c9 = (char) i18;
                    if (c9 == 2) {
                        zzbuVar = (zzbu) 2fU.A04(parcel, zzbu.CREATOR, i18);
                    } else if (c9 == 3) {
                        2fU.A0D(parcel, i18, 4);
                        i15 = parcel.readInt();
                    } else if (c9 == 4) {
                        2fU.A0D(parcel, i18, 4);
                        i16 = parcel.readInt();
                    } else if (c9 != 5) {
                        2fU.A09(parcel, i18);
                    } else {
                        2fU.A0D(parcel, i18, 4);
                        i17 = parcel.readInt();
                    }
                }
                2fU.A08(parcel, iA020);
                barcode$DriverLicense = new zzbj();
                barcode$DriverLicense.A03 = zzbuVar;
                barcode$DriverLicense.A00 = i15;
                barcode$DriverLicense.A01 = i16;
                barcode$DriverLicense.A02 = i17;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 13:
                int iA021 = 2fU.A00(parcel);
                String strA032 = null;
                String strA033 = null;
                String strA034 = null;
                while (parcel.dataPosition() < iA021) {
                    int i19 = parcel.readInt();
                    char c10 = (char) i19;
                    if (c10 == 2) {
                        strA032 = 2fU.A05(parcel, i19);
                    } else if (c10 != 3) {
                        strA034 = A03(parcel, strA034, c10, 4, i19);
                    } else {
                        strA033 = 2fU.A05(parcel, i19);
                    }
                }
                2fU.A08(parcel, iA021);
                barcode$DriverLicense = new zzbu();
                1Zx.A02(strA032);
                barcode$DriverLicense.A00 = strA032;
                1Zx.A02(strA033);
                barcode$DriverLicense.A01 = strA033;
                1Zx.A02(strA034);
                barcode$DriverLicense.A02 = strA034;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 14:
                int iA022 = 2fU.A00(parcel);
                boolean zA0E3 = false;
                String strA035 = null;
                while (parcel.dataPosition() < iA022) {
                    int i20 = parcel.readInt();
                    char c11 = (char) i20;
                    if (c11 == 1) {
                        strA035 = 2fU.A05(parcel, i20);
                    } else if (c11 != 2) {
                        2fU.A09(parcel, i20);
                    } else {
                        zA0E3 = 2fU.A0E(parcel, i20);
                    }
                }
                2fU.A08(parcel, iA022);
                barcode$DriverLicense = new zzb();
                barcode$DriverLicense.A00 = strA035;
                barcode$DriverLicense.A01 = zA0E3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 15:
                int iA023 = 2fU.A00(parcel);
                String strA036 = null;
                int iA024 = 0;
                while (parcel.dataPosition() < iA023) {
                    int i21 = parcel.readInt();
                    char c12 = (char) i21;
                    if (c12 != 1) {
                        strA036 = A03(parcel, strA036, c12, 2, i21);
                    } else {
                        iA024 = A01(parcel, i21);
                    }
                }
                2fU.A08(parcel, iA023);
                barcode$DriverLicense = new zzcj();
                barcode$DriverLicense.A00 = iA024;
                barcode$DriverLicense.A01 = strA036;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 16:
                int iA025 = 2fU.A00(parcel);
                ArrayList arrayListA08 = null;
                int iA026 = 0;
                boolean zA0E4 = false;
                boolean zA0E5 = false;
                boolean zA0E6 = false;
                boolean zA0E7 = false;
                while (parcel.dataPosition() < iA025) {
                    int i22 = parcel.readInt();
                    switch ((char) i22) {
                        case TonePalette.NEUTRAL /* 1 */:
                            iA026 = A01(parcel, i22);
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            zA0E4 = 2fU.A0E(parcel, i22);
                            break;
                        case 3:
                            zA0E5 = 2fU.A0E(parcel, i22);
                            break;
                        case 4:
                            zA0E6 = 2fU.A0E(parcel, i22);
                            break;
                        case 5:
                            zA0E7 = 2fU.A0E(parcel, i22);
                            break;
                        case 6:
                            arrayListA08 = 2fU.A07(parcel, zzb.CREATOR, i22);
                            break;
                        default:
                            2fU.A09(parcel, i22);
                            break;
                    }
                }
                2fU.A08(parcel, iA025);
                barcode$DriverLicense = new zzcl();
                barcode$DriverLicense.A00 = iA026;
                barcode$DriverLicense.A02 = zA0E4;
                barcode$DriverLicense.A03 = zA0E5;
                barcode$DriverLicense.A04 = zA0E6;
                barcode$DriverLicense.A05 = zA0E7;
                barcode$DriverLicense.A01 = arrayListA08;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 17:
                int iA027 = 2fU.A00(parcel);
                String strA037 = null;
                byte[] bArrA0F = null;
                String strA038 = null;
                int iA028 = 0;
                while (parcel.dataPosition() < iA027) {
                    int i23 = parcel.readInt();
                    char c13 = (char) i23;
                    if (c13 == 2) {
                        iA028 = A01(parcel, i23);
                    } else if (c13 == 3) {
                        strA037 = 2fU.A05(parcel, i23);
                    } else if (c13 != 4) {
                        strA038 = A03(parcel, strA038, c13, 5, i23);
                    } else {
                        bArrA0F = 2fU.A0F(parcel, i23);
                    }
                }
                2fU.A08(parcel, iA027);
                barcode$DriverLicense = new zzgp();
                barcode$DriverLicense.A00 = iA028;
                barcode$DriverLicense.A01 = strA037;
                barcode$DriverLicense.A03 = bArrA0F;
                barcode$DriverLicense.A02 = strA038;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 18:
                int iA029 = 2fU.A00(parcel);
                String strA039 = null;
                DataHolder dataHolder = null;
                while (parcel.dataPosition() < iA029) {
                    int i24 = parcel.readInt();
                    char c14 = (char) i24;
                    if (c14 == 1) {
                        strA039 = 2fU.A05(parcel, i24);
                    } else if (c14 != 2) {
                        2fU.A09(parcel, i24);
                    } else {
                        dataHolder = (DataHolder) 2fU.A04(parcel, DataHolder.CREATOR, i24);
                    }
                }
                2fU.A08(parcel, iA029);
                barcode$DriverLicense = new zzhf();
                barcode$DriverLicense.A01 = strA039;
                barcode$DriverLicense.A00 = dataHolder;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 19:
                int iA030 = 2fU.A00(parcel);
                int i25 = 0;
                String strA040 = null;
                String strA041 = null;
                boolean zA0E8 = false;
                while (parcel.dataPosition() < iA030) {
                    int i26 = parcel.readInt();
                    char c15 = (char) i26;
                    if (c15 == 2) {
                        strA040 = 2fU.A05(parcel, i26);
                    } else if (c15 == 3) {
                        strA041 = 2fU.A05(parcel, i26);
                    } else if (c15 == 4) {
                        2fU.A0D(parcel, i26, 4);
                        i25 = parcel.readInt();
                    } else if (c15 != 5) {
                        2fU.A09(parcel, i26);
                    } else {
                        zA0E8 = 2fU.A0E(parcel, i26);
                    }
                }
                2fU.A08(parcel, iA030);
                barcode$DriverLicense = new zzhg();
                barcode$DriverLicense.A01 = strA040;
                barcode$DriverLicense.A02 = strA041;
                barcode$DriverLicense.A00 = i25;
                barcode$DriverLicense.A03 = zA0E8;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 20:
                int iA031 = 2fU.A00(parcel);
                String strA042 = null;
                while (parcel.dataPosition() < iA031) {
                    int i27 = parcel.readInt();
                    strA042 = A03(parcel, strA042, (char) i27, 1, i27);
                }
                2fU.A08(parcel, iA031);
                barcode$DriverLicense = new zzhu();
                barcode$DriverLicense.A00 = strA042;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 21:
                int iA032 = 2fU.A00(parcel);
                String strA043 = null;
                byte bA01 = 0;
                byte bA02 = 0;
                while (parcel.dataPosition() < iA032) {
                    int i28 = parcel.readInt();
                    char c16 = (char) i28;
                    if (c16 == 2) {
                        bA01 = (byte) A01(parcel, i28);
                    } else if (c16 != 3) {
                        strA043 = A03(parcel, strA043, c16, 4, i28);
                    } else {
                        bA02 = (byte) A01(parcel, i28);
                    }
                }
                2fU.A08(parcel, iA032);
                barcode$DriverLicense = new zzk();
                barcode$DriverLicense.A00 = bA01;
                barcode$DriverLicense.A01 = bA02;
                barcode$DriverLicense.A02 = strA043;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 22:
                int iA033 = 2fU.A00(parcel);
                String strA044 = null;
                String strA045 = null;
                String strA046 = null;
                String strA047 = null;
                String strA048 = null;
                String strA049 = null;
                String strA050 = null;
                int iA034 = 0;
                byte bA03 = 0;
                byte bA04 = 0;
                byte bA05 = 0;
                byte bA06 = 0;
                while (parcel.dataPosition() < iA033) {
                    int i29 = parcel.readInt();
                    switch ((char) i29) {
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            iA034 = A01(parcel, i29);
                            break;
                        case 3:
                            strA044 = 2fU.A05(parcel, i29);
                            break;
                        case 4:
                            strA045 = 2fU.A05(parcel, i29);
                            break;
                        case 5:
                            strA046 = 2fU.A05(parcel, i29);
                            break;
                        case 6:
                            strA047 = 2fU.A05(parcel, i29);
                            break;
                        case 7:
                            strA048 = 2fU.A05(parcel, i29);
                            break;
                        case '\b':
                            strA049 = 2fU.A05(parcel, i29);
                            break;
                        case '\t':
                            bA03 = (byte) A01(parcel, i29);
                            break;
                        case '\n':
                            bA04 = (byte) A01(parcel, i29);
                            break;
                        case 11:
                            bA05 = (byte) A01(parcel, i29);
                            break;
                        case '\f':
                            bA06 = (byte) A01(parcel, i29);
                            break;
                        case '\r':
                            strA050 = 2fU.A05(parcel, i29);
                            break;
                        default:
                            2fU.A09(parcel, i29);
                            break;
                    }
                }
                2fU.A08(parcel, iA033);
                barcode$DriverLicense = new zzn();
                barcode$DriverLicense.A04 = iA034;
                barcode$DriverLicense.A05 = strA044;
                barcode$DriverLicense.A06 = strA045;
                barcode$DriverLicense.A07 = strA046;
                barcode$DriverLicense.A08 = strA047;
                barcode$DriverLicense.A09 = strA048;
                barcode$DriverLicense.A0A = strA049;
                barcode$DriverLicense.A00 = bA03;
                barcode$DriverLicense.A01 = bA04;
                barcode$DriverLicense.A02 = bA05;
                barcode$DriverLicense.A03 = bA06;
                barcode$DriverLicense.A0B = strA050;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 23:
                PendingIntent pendingIntent = (PendingIntent) 18m.A0C(parcel, ReviewInfo.class);
                boolean zA1O = 18n.A1O(parcel);
                barcode$DriverLicense = new com.google.android.play.core.review.zza();
                if (pendingIntent == null) {
                    throw 001.A0U("Null pendingIntent");
                }
                barcode$DriverLicense.A00 = pendingIntent;
                barcode$DriverLicense.A01 = zA1O;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 24:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    synchronized (0BR.A00) {
                    }
                    return null;
                }
                barcode$DriverLicense = new zzm();
                ((zzm) barcode$DriverLicense).A00 = new Messenger(strongBinder);
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 25:
                csz.A0n(parcel);
                Parcelable.Creator creator = ClipsMask.CREATOR;
                barcode$DriverLicense = new ClipsMask(parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat()), parcel.readInt() != 0 ? 4HW.A0m(parcel) : null, parcel.readString(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), 18n.A1O(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 26:
                String strA0p = ANR.A0p(parcel);
                int i30 = parcel.readInt();
                int i31 = parcel.readInt();
                String string = parcel.readString();
                boolean zA1O2 = 18n.A1O(parcel);
                csz.A0n(strA0p);
                barcode$DriverLicense = new ArenaFeedback();
                barcode$DriverLicense.A02 = strA0p;
                barcode$DriverLicense.A00 = i30;
                barcode$DriverLicense.A01 = i31;
                barcode$DriverLicense.A03 = string;
                barcode$DriverLicense.A04 = zA1O2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 27:
                String strA0p2 = ANR.A0p(parcel);
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                ArenaCategoryRef arenaCategoryRef = parcel.readInt() == 0 ? null : (ArenaCategoryRef) ArenaCategoryRef.CREATOR.createFromParcel(parcel);
                csz.A0n(strA0p2);
                barcode$DriverLicense = new ArenaCategoryRef();
                barcode$DriverLicense.A02 = strA0p2;
                barcode$DriverLicense.A03 = string2;
                barcode$DriverLicense.A01 = string3;
                barcode$DriverLicense.A00 = arenaCategoryRef;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 28:
                String strA0p3 = ANR.A0p(parcel);
                String string4 = parcel.readString();
                ArenaEventKind$Ugc arenaEventKind$Ugc = (ArenaEventKind$Ugc) 18m.A0C(parcel, ArenaEvent.class);
                ArenaCategoryRef arenaCategoryRef2 = (ArenaCategoryRef) ArenaCategoryRef.CREATOR.createFromParcel(parcel);
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                Long lA0c = parcel.readInt() == 0 ? null : 18m.A0c(parcel);
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                Long lA0c2 = parcel.readInt() == 0 ? null : 18m.A0c(parcel);
                int i32 = parcel.readInt();
                ArrayList arrayListA12 = 001.A10(i32);
                for (int i33 = 0; i33 != i32; i33++) {
                    arrayListA12.add(18m.A0C(parcel, ArenaEvent.class));
                }
                Integer numA0m = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                ArrayList arrayListA13 = null;
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                if (parcel.readInt() != 0) {
                    int i34 = parcel.readInt();
                    arrayListA13 = 001.A10(i34);
                    int iA035 = 0;
                    while (iA035 != i34) {
                        iA035 = AbstractC1602L6v.A09(parcel, ArenaSocialPost.CREATOR, arrayListA13, iA035);
                    }
                }
                ArenaUpvoteState arenaUpvoteState = (ArenaUpvoteState) 18m.A0C(parcel, ArenaEvent.class);
                18n.A1B(strA0p3, string4, arenaEventKind$Ugc, arenaCategoryRef2);
                barcode$DriverLicense = new ArenaEvent();
                barcode$DriverLicense.A0A = strA0p3;
                barcode$DriverLicense.A0E = string4;
                barcode$DriverLicense.A01 = arenaEventKind$Ugc;
                barcode$DriverLicense.A00 = arenaCategoryRef2;
                barcode$DriverLicense.A0D = string5;
                barcode$DriverLicense.A08 = string6;
                barcode$DriverLicense.A0B = string7;
                barcode$DriverLicense.A05 = lA0c;
                barcode$DriverLicense.A0C = string8;
                barcode$DriverLicense.A09 = string9;
                barcode$DriverLicense.A04 = lA0c2;
                barcode$DriverLicense.A0F = arrayListA12;
                barcode$DriverLicense.A03 = numA0m;
                barcode$DriverLicense.A06 = string10;
                barcode$DriverLicense.A07 = string11;
                barcode$DriverLicense.A0G = arrayListA13;
                barcode$DriverLicense.A02 = arenaUpvoteState;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 29:
                String strA0p4 = ANR.A0p(parcel);
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                boolean zA1O3 = 18n.A1O(parcel);
                barcode$DriverLicense = new ArenaEventKind$Ugc();
                barcode$DriverLicense.A00 = strA0p4;
                barcode$DriverLicense.A01 = string12;
                barcode$DriverLicense.A02 = string13;
                barcode$DriverLicense.A03 = string14;
                barcode$DriverLicense.A04 = zA1O3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 30:
                String strA0p5 = ANR.A0p(parcel);
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                String string17 = parcel.readString();
                String string18 = parcel.readString();
                String string19 = parcel.readString();
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                String string22 = parcel.readString();
                String string23 = parcel.readString();
                String string24 = parcel.readString();
                String string25 = parcel.readString();
                ArenaMarketGroup arenaMarketGroup = parcel.readInt() == 0 ? null : (ArenaMarketGroup) ArenaMarketGroup.CREATOR.createFromParcel(parcel);
                String string26 = parcel.readString();
                String string27 = parcel.readString();
                Float fValueOf = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                Float fValueOf2 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                String string28 = parcel.readString();
                MCH mchValueOf = MCH.valueOf(parcel.readString());
                long j = parcel.readLong();
                int i35 = parcel.readInt();
                Integer numA0m2 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                Long lA0k = AbstractC1603L6w.A0k(parcel);
                boolean zA0n = 002.A0n(parcel.readInt());
                Long lA0k2 = AbstractC1603L6w.A0k(parcel);
                Long lA0k3 = AbstractC1603L6w.A0k(parcel);
                Long lA0k4 = AbstractC1603L6w.A0k(parcel);
                Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(AbstractC1602L6v.A1W(parcel));
                ArenaFeedback arenaFeedback = (ArenaFeedback) 18m.A0C(parcel, ArenaMarket.class);
                ArenaUpvoteState arenaUpvoteState2 = (ArenaUpvoteState) 18m.A0C(parcel, ArenaMarket.class);
                String string29 = parcel.readString();
                ArenaEvent arenaEvent = parcel.readInt() == 0 ? null : (ArenaEvent) ArenaEvent.CREATOR.createFromParcel(parcel);
                String string30 = parcel.readString();
                String string31 = parcel.readString();
                String string32 = parcel.readString();
                18m.A1A(strA0p5, string15, string16);
                csz.A0k(string21);
                csz.A0q(mchValueOf, 18);
                barcode$DriverLicense = new ArenaMarket();
                barcode$DriverLicense.A0M = strA0p5;
                barcode$DriverLicense.A0I = string15;
                barcode$DriverLicense.A0G = string16;
                barcode$DriverLicense.A0H = string17;
                barcode$DriverLicense.A0O = string18;
                barcode$DriverLicense.A0P = string19;
                barcode$DriverLicense.A0F = string20;
                barcode$DriverLicense.A0W = string21;
                barcode$DriverLicense.A0T = string22;
                barcode$DriverLicense.A0S = string23;
                barcode$DriverLicense.A0R = string24;
                barcode$DriverLicense.A0Q = string25;
                barcode$DriverLicense.A04 = arenaMarketGroup;
                barcode$DriverLicense.A0J = string26;
                barcode$DriverLicense.A0N = string27;
                barcode$DriverLicense.A08 = fValueOf;
                barcode$DriverLicense.A09 = fValueOf2;
                barcode$DriverLicense.A0L = string28;
                barcode$DriverLicense.A05 = mchValueOf;
                barcode$DriverLicense.A01 = j;
                barcode$DriverLicense.A00 = i35;
                barcode$DriverLicense.A0A = numA0m2;
                barcode$DriverLicense.A0E = lA0k;
                barcode$DriverLicense.A0Y = zA0n;
                barcode$DriverLicense.A0B = lA0k2;
                barcode$DriverLicense.A0C = lA0k3;
                barcode$DriverLicense.A0D = lA0k4;
                barcode$DriverLicense.A07 = boolValueOf;
                barcode$DriverLicense.A02 = arenaFeedback;
                barcode$DriverLicense.A06 = arenaUpvoteState2;
                barcode$DriverLicense.A0K = string29;
                barcode$DriverLicense.A03 = arenaEvent;
                barcode$DriverLicense.A0U = string30;
                barcode$DriverLicense.A0X = string31;
                barcode$DriverLicense.A0V = string32;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 31:
                String strA0p6 = ANR.A0p(parcel);
                String string33 = parcel.readString();
                String string34 = parcel.readString();
                int i36 = parcel.readInt();
                ArrayList arrayListA14 = 001.A10(i36);
                int iA036 = 0;
                while (iA036 != i36) {
                    iA036 = AbstractC1602L6v.A09(parcel, ArenaMarket.CREATOR, arrayListA14, iA036);
                }
                ArenaUpvoteState arenaUpvoteState3 = (ArenaUpvoteState) 18m.A0C(parcel, ArenaMarketGroup.class);
                Integer numA0m3 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                boolean zA1O4 = 18n.A1O(parcel);
                String string35 = parcel.readString();
                ArenaMarketGroupSelectorContent arenaMarketGroupSelectorContent = parcel.readInt() != 0 ? (ArenaMarketGroupSelectorContent) ArenaMarketGroupSelectorContent.CREATOR.createFromParcel(parcel) : null;
                18m.A1A(strA0p6, string33, string34);
                barcode$DriverLicense = new ArenaMarketGroup();
                barcode$DriverLicense.A04 = strA0p6;
                barcode$DriverLicense.A03 = string33;
                barcode$DriverLicense.A06 = string34;
                barcode$DriverLicense.A07 = arrayListA14;
                barcode$DriverLicense.A01 = arenaUpvoteState3;
                barcode$DriverLicense.A02 = numA0m3;
                barcode$DriverLicense.A08 = zA1O4;
                barcode$DriverLicense.A05 = string35;
                barcode$DriverLicense.A00 = arenaMarketGroupSelectorContent;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 32:
                csz.A0n(parcel);
                ArenaMarketGroupSelector arenaMarketGroupSelector = (ArenaMarketGroupSelector) 18m.A0C(parcel, ArenaMarketGroupSelectorContent.class);
                int i37 = parcel.readInt();
                LinkedHashMap linkedHashMapA0m2 = Dhg.A0m(i37);
                for (int i38 = 0; i38 != i37; i38++) {
                    linkedHashMapA0m2.put(parcel.readString(), ArenaMarketGroupSelectorMarket.CREATOR.createFromParcel(parcel));
                }
                csz.A0n(arenaMarketGroupSelector);
                barcode$DriverLicense = new ArenaMarketGroupSelectorContent();
                barcode$DriverLicense.A00 = arenaMarketGroupSelector;
                barcode$DriverLicense.A01 = linkedHashMapA0m2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 33:
                String strA0p7 = ANR.A0p(parcel);
                MCH mchValueOf2 = MCH.valueOf(parcel.readString());
                int i39 = parcel.readInt();
                ArrayList arrayListA15 = 001.A10(i39);
                int iA037 = 0;
                while (iA037 != i39) {
                    iA037 = AbstractC1602L6v.A09(parcel, ArenaMarketOutcome.CREATOR, arrayListA15, iA037);
                }
                csz.A0n(strA0p7);
                csz.A0o(mchValueOf2);
                barcode$DriverLicense = new ArenaMarketGroupSelectorMarket();
                barcode$DriverLicense.A01 = strA0p7;
                barcode$DriverLicense.A00 = mchValueOf2;
                barcode$DriverLicense.A02 = arrayListA15;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 34:
                String strA0p8 = ANR.A0p(parcel);
                String string36 = parcel.readString();
                String string37 = parcel.readString();
                int i40 = parcel.readInt();
                long j2 = parcel.readLong();
                boolean z = parcel.readInt() != 0;
                boolean zA1X = AbstractC1602L6v.A1X(parcel);
                Integer numA0m4 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                int i41 = parcel.readInt();
                boolean zA1W = AbstractC1602L6v.A1W(parcel);
                String string38 = parcel.readString();
                int i42 = parcel.readInt();
                int i43 = parcel.readInt();
                Integer numA0m5 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                Long lA0c3 = parcel.readInt() == 0 ? null : 18m.A0c(parcel);
                MBQ mbqValueOf = parcel.readInt() == 0 ? null : MBQ.valueOf(parcel.readString());
                MBQ mbqValueOf2 = parcel.readInt() == 0 ? null : MBQ.valueOf(parcel.readString());
                String string39 = parcel.readString();
                String string40 = parcel.readString();
                String string41 = parcel.readString();
                String string42 = parcel.readString();
                String string43 = parcel.readString();
                Integer numA0m6 = parcel.readInt() != 0 ? 4HW.A0m(parcel) : null;
                18m.A1A(strA0p8, string36, string37);
                barcode$DriverLicense = new ArenaMarketOutcome();
                barcode$DriverLicense.A0F = strA0p8;
                barcode$DriverLicense.A0H = string36;
                barcode$DriverLicense.A0G = string37;
                barcode$DriverLicense.A00 = i40;
                barcode$DriverLicense.A04 = j2;
                barcode$DriverLicense.A0L = z;
                barcode$DriverLicense.A0M = zA1X;
                barcode$DriverLicense.A07 = numA0m4;
                barcode$DriverLicense.A02 = i41;
                barcode$DriverLicense.A0K = zA1W;
                barcode$DriverLicense.A0J = string38;
                barcode$DriverLicense.A03 = i42;
                barcode$DriverLicense.A01 = i43;
                barcode$DriverLicense.A08 = numA0m5;
                barcode$DriverLicense.A0A = lA0c3;
                barcode$DriverLicense.A06 = mbqValueOf;
                barcode$DriverLicense.A05 = mbqValueOf2;
                barcode$DriverLicense.A0B = string39;
                barcode$DriverLicense.A0E = string40;
                barcode$DriverLicense.A0D = string41;
                barcode$DriverLicense.A0C = string42;
                barcode$DriverLicense.A0I = string43;
                barcode$DriverLicense.A09 = numA0m6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 35:
                String strA0p9 = ANR.A0p(parcel);
                String string44 = parcel.readString();
                if (string44.equals("THREADS")) {
                    num = 0Rv.A00;
                } else {
                    if (!string44.equals("FACEBOOK")) {
                        throw 001.A0O(string44);
                    }
                    num = 0Rv.A01;
                }
                String string45 = parcel.readString();
                String string46 = parcel.readString();
                String string47 = parcel.readString();
                boolean zA1O5 = 18n.A1O(parcel);
                String string48 = parcel.readString();
                long j3 = parcel.readLong();
                String string49 = parcel.readString();
                Long lA0c4 = parcel.readInt() == 0 ? null : 18m.A0c(parcel);
                Long lA0c5 = parcel.readInt() != 0 ? 18m.A0c(parcel) : null;
                4HX.A1O(strA0p9, string45, string46);
                csz.A0j(string48);
                csz.A0l(string49);
                barcode$DriverLicense = new ArenaSocialPost();
                barcode$DriverLicense.A07 = strA0p9;
                barcode$DriverLicense.A01 = num;
                barcode$DriverLicense.A06 = string45;
                barcode$DriverLicense.A05 = string46;
                barcode$DriverLicense.A04 = string47;
                barcode$DriverLicense.A0A = zA1O5;
                barcode$DriverLicense.A09 = string48;
                barcode$DriverLicense.A00 = j3;
                barcode$DriverLicense.A08 = string49;
                barcode$DriverLicense.A03 = lA0c4;
                barcode$DriverLicense.A02 = lA0c5;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 36:
                int iA038 = AbstractC1600L6t.A07(parcel);
                LinkedHashMap linkedHashMapA0m3 = Dhg.A0m(iA038);
                for (int i44 = 0; i44 != iA038; i44++) {
                    linkedHashMapA0m3.put(parcel.readString(), parcel.readString());
                }
                barcode$DriverLicense = new ArenaMarketGroupSelection();
                barcode$DriverLicense.A00 = linkedHashMapA0m3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 37:
                int iA039 = AbstractC1600L6t.A07(parcel);
                ArrayList arrayListA16 = 001.A10(iA039);
                int iA040 = 0;
                for (int i45 = 0; i45 != iA039; i45++) {
                    arrayListA16.add(18m.A0C(parcel, ArenaMarketGroupSelector.class));
                }
                int i46 = parcel.readInt();
                ArrayList arrayListA17 = 001.A10(i46);
                int iA041 = 0;
                while (iA041 != i46) {
                    iA041 = AbstractC1602L6v.A09(parcel, ArenaMarketGroupSelectorDimension.CREATOR, arrayListA17, iA041);
                }
                int i47 = parcel.readInt();
                ArrayList arrayListA18 = 001.A10(i47);
                while (iA040 != i47) {
                    iA040 = AbstractC1602L6v.A09(parcel, ArenaMarketGroupSelectorChoice.CREATOR, arrayListA18, iA040);
                }
                barcode$DriverLicense = new ArenaMarketGroupSelector();
                barcode$DriverLicense.A02 = arrayListA16;
                barcode$DriverLicense.A01 = arrayListA17;
                barcode$DriverLicense.A00 = arrayListA18;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 38:
                String strA0p10 = ANR.A0p(parcel);
                String string50 = parcel.readString();
                ArenaMarketGroupSelection arenaMarketGroupSelection = (ArenaMarketGroupSelection) ArenaMarketGroupSelection.CREATOR.createFromParcel(parcel);
                csz.A0n(strA0p10);
                csz.A0f(arenaMarketGroupSelection);
                barcode$DriverLicense = new ArenaMarketGroupSelectorChoice();
                barcode$DriverLicense.A01 = strA0p10;
                barcode$DriverLicense.A02 = string50;
                barcode$DriverLicense.A00 = arenaMarketGroupSelection;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 39:
                String strA0p11 = ANR.A0p(parcel);
                String string51 = parcel.readString();
                int i48 = parcel.readInt();
                ArrayList arrayListA19 = 001.A10(i48);
                int iA042 = 0;
                while (iA042 != i48) {
                    iA042 = AbstractC1602L6v.A09(parcel, ArenaMarketGroupSelectorOption.CREATOR, arrayListA19, iA042);
                }
                csz.A0n(strA0p11);
                csz.A0o(string51);
                barcode$DriverLicense = new ArenaMarketGroupSelectorDimension();
                barcode$DriverLicense.A00 = strA0p11;
                barcode$DriverLicense.A01 = string51;
                barcode$DriverLicense.A02 = arrayListA19;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 40:
                String strA0p12 = ANR.A0p(parcel);
                String string52 = parcel.readString();
                csz.A0n(strA0p12);
                csz.A0o(string52);
                barcode$DriverLicense = new ArenaMarketGroupSelectorOption();
                barcode$DriverLicense.A00 = strA0p12;
                barcode$DriverLicense.A01 = string52;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 41:
                String strA0p13 = ANR.A0p(parcel);
                String string53 = parcel.readString();
                String string54 = parcel.readString();
                String string55 = parcel.readString();
                int i49 = parcel.readInt();
                String string56 = parcel.readString();
                Integer numA0m7 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                Long lA0c6 = parcel.readInt() != 0 ? 18m.A0c(parcel) : null;
                18m.A1A(strA0p13, string53, string54);
                csz.A0i(string56);
                barcode$DriverLicense = new ArenaFriendPosition();
                barcode$DriverLicense.A03 = strA0p13;
                barcode$DriverLicense.A07 = string53;
                barcode$DriverLicense.A04 = string54;
                barcode$DriverLicense.A06 = string55;
                barcode$DriverLicense.A00 = i49;
                barcode$DriverLicense.A05 = string56;
                barcode$DriverLicense.A01 = numA0m7;
                barcode$DriverLicense.A02 = lA0c6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 42:
                String strA0p14 = ANR.A0p(parcel);
                String string57 = parcel.readString();
                String string58 = parcel.readString();
                csz.A0n(strA0p14);
                csz.A0o(string57);
                barcode$DriverLicense = new ArenaUserIdentity();
                barcode$DriverLicense.A00 = strA0p14;
                barcode$DriverLicense.A01 = string57;
                barcode$DriverLicense.A02 = string58;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 43:
                String strA0p15 = ANR.A0p(parcel);
                int i50 = parcel.readInt();
                csz.A0n(strA0p15);
                barcode$DriverLicense = new ArenaEmojiReactionCount();
                barcode$DriverLicense.A01 = strA0p15;
                barcode$DriverLicense.A00 = i50;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                String strA0p16 = ANR.A0p(parcel);
                int i51 = parcel.readInt();
                int i52 = parcel.readInt();
                ArrayList arrayListA110 = 001.A10(i52);
                int iA043 = 0;
                while (iA043 != i52) {
                    iA043 = AbstractC1602L6v.A09(parcel, ArenaEmojiReactionCount.CREATOR, arrayListA110, iA043);
                }
                int i53 = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i53);
                for (int i54 = 0; i54 != i53; i54++) {
                    linkedHashSet.add(parcel.readString());
                }
                boolean zA1O6 = 18n.A1O(parcel);
                csz.A0n(strA0p16);
                barcode$DriverLicense = new ArenaEmojiReactionState();
                barcode$DriverLicense.A01 = strA0p16;
                barcode$DriverLicense.A00 = i51;
                barcode$DriverLicense.A02 = arrayListA110;
                barcode$DriverLicense.A03 = linkedHashSet;
                barcode$DriverLicense.A04 = zA1O6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 45:
                String strA0p17 = ANR.A0p(parcel);
                int i55 = parcel.readInt();
                int i56 = parcel.readInt();
                csz.A0n(strA0p17);
                barcode$DriverLicense = new ArenaAttachedPhoto();
                barcode$DriverLicense.A02 = strA0p17;
                barcode$DriverLicense.A01 = i55;
                barcode$DriverLicense.A00 = i56;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 46:
                String strA0p18 = ANR.A0p(parcel);
                String string59 = parcel.readString();
                String string60 = parcel.readString();
                Integer numA0m8 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                Integer numA0m9 = parcel.readInt() != 0 ? 4HW.A0m(parcel) : null;
                csz.A0n(strA0p18);
                csz.A0o(string59);
                barcode$DriverLicense = new ArenaGifAttachment();
                barcode$DriverLicense.A03 = strA0p18;
                barcode$DriverLicense.A04 = string59;
                barcode$DriverLicense.A02 = string60;
                barcode$DriverLicense.A01 = numA0m8;
                barcode$DriverLicense.A00 = numA0m9;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 47:
                String strA0p19 = ANR.A0p(parcel);
                String string61 = parcel.readString();
                String string62 = parcel.readString();
                String string63 = parcel.readString();
                String string64 = parcel.readString();
                String string65 = parcel.readString();
                long j4 = parcel.readLong();
                String string66 = parcel.readString();
                String string67 = parcel.readString();
                String string68 = parcel.readString();
                Integer numA0m10 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                Integer numA0m11 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                Integer numA0m12 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                String string69 = parcel.readString();
                String string70 = parcel.readString();
                String string71 = parcel.readString();
                String string72 = parcel.readString();
                String string73 = parcel.readString();
                ArenaGifAttachment arenaGifAttachment = parcel.readInt() == 0 ? null : (ArenaGifAttachment) ArenaGifAttachment.CREATOR.createFromParcel(parcel);
                ArenaAttachedPhoto arenaAttachedPhoto = parcel.readInt() == 0 ? null : (ArenaAttachedPhoto) ArenaAttachedPhoto.CREATOR.createFromParcel(parcel);
                boolean z2 = parcel.readInt() != 0;
                boolean zA1X2 = AbstractC1602L6v.A1X(parcel);
                EnumC4122MCr enumC4122MCrValueOf = parcel.readInt() == 0 ? null : EnumC4122MCr.valueOf(parcel.readString());
                String string74 = parcel.readString();
                int i57 = parcel.readInt();
                int i58 = parcel.readInt();
                int i59 = parcel.readInt();
                ArrayList arrayListA111 = 001.A10(i59);
                for (int i60 = 0; i60 != i59; i60++) {
                    arrayListA111.add(18m.A0C(parcel, ArenaTake.class));
                }
                String string75 = parcel.readString();
                ArenaTakeMarketContext arenaTakeMarketContext = parcel.readInt() == 0 ? null : (ArenaTakeMarketContext) ArenaTakeMarketContext.CREATOR.createFromParcel(parcel);
                ArenaUpvoteState arenaUpvoteState4 = (ArenaUpvoteState) 18m.A0C(parcel, ArenaTake.class);
                Integer numA0m13 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                int i61 = parcel.readInt();
                Wqj wqjValueOf = parcel.readInt() == 0 ? null : Wqj.valueOf(parcel.readString());
                int i62 = parcel.readInt();
                ArrayList arrayListA112 = 001.A10(i62);
                for (int i63 = 0; i63 != i62; i63++) {
                    arrayListA112.add(18m.A0C(parcel, ArenaTake.class));
                }
                int i64 = parcel.readInt();
                ArrayList arrayListA113 = 001.A10(i64);
                for (int i65 = 0; i65 != i64; i65++) {
                    arrayListA113.add(Wqj.valueOf(parcel.readString()));
                }
                barcode$DriverLicense = new ArenaTake(parcel.readInt() == 0 ? null : MBQ.valueOf(parcel.readString()), (ArenaEmojiReactionState) 18m.A0C(parcel, ArenaTake.class), wqjValueOf, arenaAttachedPhoto, arenaGifAttachment, parcel.readInt() == 0 ? null : (ArenaTakeAuthorRep) ArenaTakeAuthorRep.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : EnumC4138MDh.valueOf(parcel.readString()), arenaTakeMarketContext, parcel.readInt() == 0 ? null : (ArenaTakePositionTotals) ArenaTakePositionTotals.CREATOR.createFromParcel(parcel), enumC4122MCrValueOf, parcel.readInt() == 0 ? null : (ArenaTakeTicket) ArenaTakeTicket.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : (ArenaTakeTrade) ArenaTakeTrade.CREATOR.createFromParcel(parcel), arenaUpvoteState4, parcel.readInt() == 0 ? null : Boolean.valueOf(AbstractC1602L6v.A1X(parcel)), numA0m10, numA0m11, numA0m12, numA0m13, strA0p19, string61, string62, string63, string64, string65, string66, string67, string68, string69, string70, string71, string72, string73, string74, string75, arrayListA111, arrayListA112, arrayListA113, i57, i58, i61, parcel.readInt(), j4, z2, zA1X2, 18n.A1O(parcel), 002.A0n(parcel.readInt()));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 48:
                csz.A0n(parcel);
                double d3 = parcel.readDouble();
                barcode$DriverLicense = new ArenaTakeAuthorRep();
                barcode$DriverLicense.A00 = d3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 49:
                String strA0p20 = ANR.A0p(parcel);
                String string76 = parcel.readString();
                MCH mchValueOf3 = MCH.valueOf(parcel.readString());
                Long lA0c7 = parcel.readInt() == 0 ? null : 18m.A0c(parcel);
                String string77 = parcel.readString();
                Float fValueOf3 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
                Float fValueOf4 = parcel.readInt() != 0 ? Float.valueOf(parcel.readFloat()) : null;
                String string78 = parcel.readString();
                String string79 = parcel.readString();
                String string80 = parcel.readString();
                int i66 = parcel.readInt();
                ArrayList arrayListA114 = 001.A10(i66);
                int iA044 = 0;
                while (iA044 != i66) {
                    iA044 = AbstractC1602L6v.A09(parcel, ArenaTakeOutcomePreview.CREATOR, arrayListA114, iA044);
                }
                18m.A1A(strA0p20, string76, mchValueOf3);
                barcode$DriverLicense = new ArenaTakeMarketContext();
                barcode$DriverLicense.A07 = strA0p20;
                barcode$DriverLicense.A09 = string76;
                barcode$DriverLicense.A00 = mchValueOf3;
                barcode$DriverLicense.A03 = lA0c7;
                barcode$DriverLicense.A06 = string77;
                barcode$DriverLicense.A01 = fValueOf3;
                barcode$DriverLicense.A02 = fValueOf4;
                barcode$DriverLicense.A05 = string78;
                barcode$DriverLicense.A08 = string79;
                barcode$DriverLicense.A04 = string80;
                barcode$DriverLicense.A0A = arrayListA114;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 50:
                String strA0p21 = ANR.A0p(parcel);
                String string81 = parcel.readString();
                int i67 = parcel.readInt();
                boolean zA1O7 = 18n.A1O(parcel);
                String string82 = parcel.readString();
                csz.A0n(strA0p21);
                csz.A0o(string81);
                barcode$DriverLicense = new ArenaTakeOutcomePreview();
                barcode$DriverLicense.A02 = strA0p21;
                barcode$DriverLicense.A03 = string81;
                barcode$DriverLicense.A00 = i67;
                barcode$DriverLicense.A04 = zA1O7;
                barcode$DriverLicense.A01 = string82;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 51:
                Integer numA0m14 = AbstractC1600L6t.A07(parcel) == 0 ? null : 4HW.A0m(parcel);
                Integer numA0m15 = parcel.readInt() != 0 ? 4HW.A0m(parcel) : null;
                barcode$DriverLicense = new ArenaTakePositionTotals();
                barcode$DriverLicense.A00 = numA0m14;
                barcode$DriverLicense.A01 = numA0m15;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 52:
                String strA0p22 = ANR.A0p(parcel);
                if (strA0p22.equals("ACTIVE")) {
                    num2 = 0Rv.A00;
                } else if (strA0p22.equals("WON")) {
                    num2 = 0Rv.A01;
                } else if (strA0p22.equals("LOST")) {
                    num2 = 0Rv.A0C;
                } else if (strA0p22.equals("BACKED_OUT")) {
                    num2 = 0Rv.A0N;
                } else if (strA0p22.equals("VOIDED")) {
                    num2 = 0Rv.A0Y;
                } else {
                    if (!strA0p22.equals("UNKNOWN")) {
                        throw 001.A0O(strA0p22);
                    }
                    num2 = 0Rv.A0j;
                }
                Integer numA0m16 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                Integer numA0m17 = parcel.readInt() != 0 ? 4HW.A0m(parcel) : null;
                barcode$DriverLicense = new ArenaTakeTicket();
                barcode$DriverLicense.A02 = num2;
                barcode$DriverLicense.A00 = numA0m16;
                barcode$DriverLicense.A01 = numA0m17;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 53:
                String strA0p23 = ANR.A0p(parcel);
                Integer numA0m18 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                Integer numA0m19 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                Integer numA0m20 = parcel.readInt() != 0 ? 4HW.A0m(parcel) : null;
                csz.A0n(strA0p23);
                barcode$DriverLicense = new ArenaTakeTrade();
                barcode$DriverLicense.A03 = strA0p23;
                barcode$DriverLicense.A01 = numA0m18;
                barcode$DriverLicense.A00 = numA0m19;
                barcode$DriverLicense.A02 = numA0m20;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 54:
                String strA0p24 = ANR.A0p(parcel);
                int i68 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                boolean zA1X3 = AbstractC1602L6v.A1X(parcel);
                boolean zA1a = AbstractC1603L6w.A1a(parcel);
                String string83 = parcel.readString();
                csz.A0n(strA0p24);
                csz.A0i(string83);
                barcode$DriverLicense = new ArenaUpvoteState();
                barcode$DriverLicense.A02 = strA0p24;
                barcode$DriverLicense.A00 = i68;
                barcode$DriverLicense.A05 = z3;
                barcode$DriverLicense.A03 = zA1X3;
                barcode$DriverLicense.A04 = zA1a;
                barcode$DriverLicense.A01 = string83;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 55:
                csz.A0n(parcel);
                parcel.readInt();
                barcode$DriverLicense = CustomDeviceInfo.MockDevice.A00;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 56:
                csz.A0n(parcel);
                Parcelable.Creator creator2 = CustomDeviceInfo.WiredDevice.CREATOR;
                String string84 = parcel.readString();
                int i69 = parcel.readInt();
                int i70 = parcel.readInt();
                int i71 = parcel.readInt();
                int i72 = parcel.readInt();
                csz.A0n(string84);
                barcode$DriverLicense = new CustomDeviceInfo.WiredDevice();
                barcode$DriverLicense.A04 = string84;
                barcode$DriverLicense.A02 = i69;
                barcode$DriverLicense.A00 = i70;
                barcode$DriverLicense.A01 = i71;
                barcode$DriverLicense.A03 = i72;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 57:
                csz.A0n(parcel);
                0V3[] r1 = DeviceRecord.A09;
                String string85 = parcel.readString();
                String string86 = parcel.readString();
                int i73 = parcel.readInt();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                SimplePairedStateData simplePairedStateDataA0C = 18m.A0C(parcel, DeviceRecord.class);
                boolean zA1O8 = 18n.A1O(parcel);
                String string87 = parcel.readString();
                CustomDeviceInfo customDeviceInfo = (CustomDeviceInfo) 18m.A0C(parcel, DeviceRecord.class);
                int i74 = parcel.readInt();
                csz.A0n(string85);
                csz.A0o(string86);
                barcode$DriverLicense = new DeviceRecord();
                barcode$DriverLicense.A05 = string85;
                barcode$DriverLicense.A06 = string86;
                barcode$DriverLicense.A01 = i73;
                barcode$DriverLicense.A07 = arrayListCreateStringArrayList;
                barcode$DriverLicense.A02 = simplePairedStateDataA0C;
                barcode$DriverLicense.A08 = zA1O8;
                barcode$DriverLicense.A04 = string87;
                barcode$DriverLicense.A03 = customDeviceInfo;
                barcode$DriverLicense.A00 = i74;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 58:
                int iA045 = AbstractC1600L6t.A07(parcel);
                ArrayList arrayListA115 = 001.A10(iA045);
                for (int i75 = 0; i75 != iA045; i75++) {
                    arrayListA115.add(18m.A0C(parcel, AttachmentCounter.class));
                }
                barcode$DriverLicense = new AttachmentCounter();
                ((AttachmentCounter) barcode$DriverLicense).A00 = arrayListA115;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 59:
                csz.A0n(parcel);
                Parcelable.Creator creator3 = BugReportAttachment.CREATOR;
                barcode$DriverLicense = new BugReportAttachment((BugReportAttachmentMediaSource) BugReportAttachmentMediaSource.CREATOR.createFromParcel(parcel), BugReportAttachmentMediaType.valueOf(parcel.readString()), BugReportUploadPriority.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), 18n.A1O(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 60:
                barcode$DriverLicense = BugReportAttachmentMediaSource.valueOf(ANR.A0p(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 61:
                csz.A0n(parcel);
                0V3[] r2 = BugReportAttachmentResult.Failed.A05;
                barcode$DriverLicense = new BugReportAttachmentResult.Failed((BugReportAttachmentMediaSource) BugReportAttachmentMediaSource.CREATOR.createFromParcel(parcel), BugReportAttachmentMediaType.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 62:
                csz.A0n(parcel);
                0V3[] r3 = BugReportAttachmentResult.Skipped.A05;
                barcode$DriverLicense = new BugReportAttachmentResult.Skipped((BugReportAttachmentMediaSource) BugReportAttachmentMediaSource.CREATOR.createFromParcel(parcel), BugReportAttachmentMediaType.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 63:
                csz.A0n(parcel);
                barcode$DriverLicense = new BugReportAttachmentResult.Success((BugReportAttachment) BugReportAttachment.CREATOR.createFromParcel(parcel), parcel.readString());
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 64:
                csz.A0n(parcel);
                parcel.readInt();
                barcode$DriverLicense = CdsBottomSheetDimmingBehaviour.Default.A00;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 65:
                csz.A0n(parcel);
                float f2 = parcel.readFloat();
                barcode$DriverLicense = new CdsBottomSheetDimmingBehaviour.FixedAlpha();
                barcode$DriverLicense.A00 = f2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 66:
                int iA046 = AbstractC1600L6t.A07(parcel);
                barcode$DriverLicense = new CdsBottomSheetTopSpan.Dp();
                barcode$DriverLicense.A00 = iA046;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 67:
                csz.A0n(parcel);
                float f3 = parcel.readFloat();
                barcode$DriverLicense = new CdsBottomSheetTopSpan.ScreenPercent();
                barcode$DriverLicense.A00 = f3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 68:
                barcode$DriverLicense = new CdsOpenScreenConfig.BottomSheetMargins(AbstractC1600L6t.A07(parcel), parcel.readInt(), parcel.readInt(), parcel.readInt());
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 69:
                csz.A0n(parcel);
                parcel.readInt();
                barcode$DriverLicense = EmptyArgs.A00;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 70:
                barcode$DriverLicense = new C2PAMetadata(parcel.readInt() == 0 ? null : Boolean.valueOf(18n.A1O(parcel)), parcel.readInt() == 0 ? null : Boolean.valueOf(18n.A1O(parcel)), parcel.readInt() == 0 ? null : Boolean.valueOf(18n.A1O(parcel)), parcel.readInt() == 0 ? null : Boolean.valueOf(18n.A1O(parcel)), parcel.readInt() == 0 ? null : Boolean.valueOf(18n.A1O(parcel)), parcel.readInt() == 0 ? null : Boolean.valueOf(18n.A1O(parcel)), parcel.readInt() == 0 ? null : Boolean.valueOf(18n.A1O(parcel)), parcel.readInt() != 0 ? Boolean.valueOf(AbstractC1602L6v.A1W(parcel)) : null, ANR.A0p(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 71:
                barcode$DriverLicense = new IPTCMetadata(parcel.readInt() == 0 ? null : Boolean.valueOf(18n.A1O(parcel)), parcel.readInt() != 0 ? Boolean.valueOf(AbstractC1602L6v.A1W(parcel)) : null, ANR.A0p(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 72:
                int iA047 = 0;
                ArrayList arrayListA116 = null;
                if (AbstractC1600L6t.A07(parcel) == 0) {
                    arrayListA10 = null;
                } else {
                    int i76 = parcel.readInt();
                    arrayListA10 = 001.A10(i76);
                    int iA048 = 0;
                    while (iA048 != i76) {
                        iA048 = AbstractC1602L6v.A09(parcel, C2PAMetadata.CREATOR, arrayListA10, iA048);
                    }
                }
                if (parcel.readInt() != 0) {
                    int i77 = parcel.readInt();
                    arrayListA116 = 001.A10(i77);
                    while (iA047 != i77) {
                        iA047 = AbstractC1602L6v.A09(parcel, IPTCMetadata.CREATOR, arrayListA116, iA047);
                    }
                }
                barcode$DriverLicense = new ProvenanceMetadata();
                barcode$DriverLicense.A00 = arrayListA10;
                barcode$DriverLicense.A01 = arrayListA116;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 73:
                MBW mbwValueOf = MBW.valueOf(ANR.A0p(parcel));
                String string88 = parcel.readString();
                boolean z4 = parcel.readInt() != 0;
                boolean zA1X4 = AbstractC1602L6v.A1X(parcel);
                EnumC4098MBs enumC4098MBsValueOf = EnumC4098MBs.valueOf(parcel.readString());
                float f4 = parcel.readFloat();
                int i78 = parcel.readInt();
                int i79 = parcel.readInt();
                int i80 = parcel.readInt();
                csz.A0n(mbwValueOf);
                csz.A0h(enumC4098MBsValueOf);
                barcode$DriverLicense = new AiStudioHomeParams();
                barcode$DriverLicense.A05 = mbwValueOf;
                barcode$DriverLicense.A06 = string88;
                barcode$DriverLicense.A07 = z4;
                barcode$DriverLicense.A08 = zA1X4;
                barcode$DriverLicense.A04 = enumC4098MBsValueOf;
                barcode$DriverLicense.A00 = f4;
                barcode$DriverLicense.A01 = i78;
                barcode$DriverLicense.A03 = i79;
                barcode$DriverLicense.A02 = i80;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 74:
                csz.A0n(parcel);
                parcel.readInt();
                barcode$DriverLicense = new MetaAIButtonDemoArgs();
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 75:
                csz.A0n(parcel);
                parcel.readInt();
                barcode$DriverLicense = new UnifiedResponsePlaygroundDemoArgs();
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 76:
                barcode$DriverLicense = new CanvasCameraRollParams(MBT.valueOf(parcel.readString()), parcel.readString(), AbstractC1600L6t.A07(parcel), 18n.A1O(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 77:
                if (AbstractC1600L6t.A07(parcel) == 0) {
                    num3 = null;
                } else {
                    String string89 = parcel.readString();
                    if (!string89.equals("FB_POST")) {
                        throw 001.A0O(string89);
                    }
                    num3 = 0Rv.A00;
                }
                String string90 = parcel.readString();
                String string91 = parcel.readString();
                barcode$DriverLicense = new EntrypointContextParams();
                barcode$DriverLicense.A00 = num3;
                barcode$DriverLicense.A01 = string90;
                barcode$DriverLicense.A02 = string91;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 78:
                barcode$DriverLicense = new ImagineCanvasImage(MCF.valueOf(parcel.readString()), MGL.valueOf(parcel.readString()), ANR.A0p(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), 18n.A1O(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 79:
                csz.A0n(parcel);
                ImagineSource imagineSource = (ImagineSource) 18m.A0C(parcel, ImagineCanvasParams.class);
                String string92 = parcel.readString();
                String string93 = parcel.readString();
                String string94 = parcel.readString();
                String string95 = parcel.readString();
                4So r7 = parcel.readInt() == 0 ? null : 4So.valueOf(parcel.readString());
                MetaAILoggingParams metaAILoggingParams = (MetaAILoggingParams) 18m.A0C(parcel, ImagineCanvasParams.class);
                boolean z5 = parcel.readInt() != 0;
                boolean zA1X5 = AbstractC1602L6v.A1X(parcel);
                String string96 = parcel.readString();
                String string97 = parcel.readString();
                EnumC4081MBb enumC4081MBbValueOf = parcel.readInt() == 0 ? null : EnumC4081MBb.valueOf(parcel.readString());
                boolean zA0n2 = 002.A0n(parcel.readInt());
                if (parcel.readInt() == 0) {
                    arrayListA11 = null;
                } else {
                    int i81 = parcel.readInt();
                    arrayListA11 = 001.A10(i81);
                    int iA049 = 0;
                    while (iA049 != i81) {
                        iA049 = AbstractC1602L6v.A09(parcel, ImagineCanvasImage.CREATOR, arrayListA11, iA049);
                    }
                }
                boolean zA1O9 = 18n.A1O(parcel);
                if (parcel.readInt() == 0) {
                    num4 = null;
                } else {
                    String string98 = parcel.readString();
                    if (!string98.equals("USER_SELECTED_LOCAL_IMAGE")) {
                        throw 001.A0O(string98);
                    }
                    num4 = 0Rv.A00;
                }
                barcode$DriverLicense = new ImagineCanvasParams(r7, (ImageAspectRatio) 18m.A0C(parcel, ImagineCanvasParams.class), (ImageAspectRatio) 18m.A0C(parcel, ImagineCanvasParams.class), parcel.readInt() == 0 ? null : EnumC4100MBu.valueOf(parcel.readString()), imagineSource, enumC4081MBbValueOf, metaAILoggingParams, num4, string92, string93, string94, string95, string96, string97, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), arrayListA11, parcel.createStringArrayList(), parcel.readFloat(), parcel.readInt(), z5, zA1X5, zA0n2, zA1O9, 18n.A1O(parcel), 18n.A1O(parcel), 18n.A1O(parcel), 18n.A1O(parcel), 18n.A1O(parcel), 18n.A1O(parcel), 18n.A1O(parcel), 18n.A1O(parcel), 18n.A1O(parcel), 18n.A1O(parcel), 18n.A1O(parcel), 18n.A1O(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 80:
                csz.A0n(parcel);
                ImagineSource imagineSource2 = (ImagineSource) 18m.A0C(parcel, ImagineCreateParams.class);
                String string99 = parcel.readString();
                PromptParams promptParams = (PromptParams) 18m.A0C(parcel, ImagineCreateParams.class);
                boolean z6 = parcel.readInt() != 0;
                boolean zA1X6 = AbstractC1602L6v.A1X(parcel);
                boolean zA1a2 = AbstractC1603L6w.A1a(parcel);
                boolean zA1a3 = AbstractC1603L6w.A1a(parcel);
                boolean zA1a4 = AbstractC1603L6w.A1a(parcel);
                EnumC4100MBu enumC4100MBuValueOf = EnumC4100MBu.valueOf(parcel.readString());
                ImageAspectRatio imageAspectRatio = (ImageAspectRatio) 18m.A0C(parcel, ImagineCreateParams.class);
                ImagineFeature imagineFeature = (ImagineFeature) 18m.A0C(parcel, ImagineCreateParams.class);
                String string100 = parcel.readString();
                String string101 = parcel.readString();
                String string102 = parcel.readString();
                boolean zA1X7 = AbstractC1602L6v.A1X(parcel);
                String string103 = parcel.readString();
                String string104 = parcel.readString();
                String string105 = parcel.readString();
                4So r4 = parcel.readInt() == 0 ? null : 4So.valueOf(parcel.readString());
                MetaAILoggingParams metaAILoggingParams2 = (MetaAILoggingParams) 18m.A0C(parcel, ImagineCreateParams.class);
                boolean zA1O10 = 18n.A1O(parcel);
                boolean zA1O11 = 18n.A1O(parcel);
                boolean zA1O12 = 18n.A1O(parcel);
                PopoverParams popoverParams = (PopoverParams) 18m.A0C(parcel, ImagineCreateParams.class);
                int i82 = parcel.readInt();
                MediaEditParams mediaEditParams = (MediaEditParams) 18m.A0C(parcel, ImagineCreateParams.class);
                boolean zA1O13 = 18n.A1O(parcel);
                boolean zA1a5 = AbstractC1603L6w.A1a(parcel);
                boolean zA0n3 = 002.A0n(parcel.readInt());
                boolean zA1X8 = AbstractC1602L6v.A1X(parcel);
                String string106 = parcel.readString();
                String string107 = parcel.readString();
                if (string107.equals("None")) {
                    num5 = 0Rv.A00;
                } else {
                    if (!string107.equals("MEmuPregen")) {
                        throw 001.A0O(string107);
                    }
                    num5 = 0Rv.A01;
                }
                CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
                boolean zA1O14 = 18n.A1O(parcel);
                String string108 = parcel.readString();
                if (string108.equals("Never")) {
                    num6 = 0Rv.A00;
                } else if (string108.equals("MEmu")) {
                    num6 = 0Rv.A01;
                } else {
                    if (!string108.equals("MEmuCleared")) {
                        throw 001.A0O(string108);
                    }
                    num6 = 0Rv.A0C;
                }
                barcode$DriverLicense = new ImagineCreateParams(r4, parcel.readInt() == 0 ? null : (EntrypointContextParams) EntrypointContextParams.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : (MEmuClientInteractionParams) MEmuClientInteractionParams.CREATOR.createFromParcel(parcel), imageAspectRatio, enumC4100MBuValueOf, imagineFeature, imagineSource2, mediaEditParams, popoverParams, promptParams, metaAILoggingParams2, parcel.readInt() != 0 ? EnumC4132MDb.valueOf(parcel.readString()) : null, charSequence, num5, num6, string99, string100, string101, string102, string103, string104, string105, string106, i82, z6, zA1X6, zA1a2, zA1a3, zA1a4, zA1X7, zA1O10, zA1O11, zA1O12, zA1O13, zA1a5, zA0n3, zA1X8, zA1O14, AbstractC1602L6v.A1X(parcel), 18n.A1O(parcel), AbstractC1602L6v.A1W(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 81:
                adW adwValueOf = AbstractC1600L6t.A07(parcel) == 0 ? null : adW.valueOf(parcel.readString());
                MHM mhmValueOf = parcel.readInt() == 0 ? null : MHM.valueOf(parcel.readString());
                4So r5 = parcel.readInt() != 0 ? 4So.valueOf(parcel.readString()) : null;
                String string109 = parcel.readString();
                barcode$DriverLicense = new MEmuClientInteractionParams();
                barcode$DriverLicense.A01 = adwValueOf;
                barcode$DriverLicense.A02 = mhmValueOf;
                barcode$DriverLicense.A00 = r5;
                barcode$DriverLicense.A03 = string109;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 82:
                String strA0p25 = ANR.A0p(parcel);
                if (strA0p25.equals("GENERATED")) {
                    num7 = 0Rv.A00;
                } else if (strA0p25.equals("CREATOR")) {
                    num7 = 0Rv.A01;
                } else {
                    if (!strA0p25.equals("GENERIC")) {
                        throw 001.A0O(strA0p25);
                    }
                    num7 = 0Rv.A0C;
                }
                String string110 = parcel.readString();
                String string111 = parcel.readString();
                String string112 = parcel.readString();
                csz.A0o(string110);
                barcode$DriverLicense = new PromptSummaryData();
                barcode$DriverLicense.A00 = num7;
                barcode$DriverLicense.A03 = string110;
                barcode$DriverLicense.A01 = string111;
                barcode$DriverLicense.A02 = string112;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 83:
                String strA0p26 = ANR.A0p(parcel);
                long j5 = parcel.readLong();
                String string113 = parcel.readString();
                String string114 = parcel.readString();
                boolean zA1O15 = 18n.A1O(parcel);
                String string115 = parcel.readString();
                csz.A0n(strA0p26);
                csz.A0f(string113);
                barcode$DriverLicense = new StoryPromptMetadata();
                barcode$DriverLicense.A03 = strA0p26;
                barcode$DriverLicense.A00 = j5;
                barcode$DriverLicense.A01 = string113;
                barcode$DriverLicense.A04 = string114;
                barcode$DriverLicense.A05 = zA1O15;
                barcode$DriverLicense.A02 = string115;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 84:
                String strA0p27 = ANR.A0p(parcel);
                if (strA0p27.equals("CANVAS_IMAGE")) {
                    num8 = 0Rv.A00;
                } else if (strA0p27.equals("CANVAS_IMAGE_MEMU")) {
                    num8 = 0Rv.A01;
                } else if (strA0p27.equals("META_AI_SENT_IMAGE")) {
                    num8 = 0Rv.A0C;
                } else if (strA0p27.equals("META_AI_SENT_MEMU_IMAGE")) {
                    num8 = 0Rv.A0N;
                } else if (strA0p27.equals("USER_SENT_IMAGE_IN_CHAT_THREAD")) {
                    num8 = 0Rv.A0Y;
                } else {
                    if (!strA0p27.equals("USER_SELECTED_LOCAL_IMAGE")) {
                        throw 001.A0O(strA0p27);
                    }
                    num8 = 0Rv.A0j;
                }
                barcode$DriverLicense = new EditCanvasMediaParams((ImageAspectRatio) 18m.A0C(parcel, EditCanvasMediaParams.class), (MediaEditE2eeParams) 18m.A0C(parcel, EditCanvasMediaParams.class), num8, parcel.readInt() == 0 ? null : 4HW.A0m(parcel), parcel.readInt() != 0 ? 4HW.A0m(parcel) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 85:
                csz.A0n(parcel);
                barcode$DriverLicense = new ImagineEditCanvasParams(parcel.readInt() == 0 ? null : 4So.valueOf(parcel.readString()), MEJ.valueOf(parcel.readString()), (EditCanvasMediaParams) EditCanvasMediaParams.CREATOR.createFromParcel(parcel), (ImagineSource) 18m.A0C(parcel, ImagineEditCanvasParams.class), (MetaAILoggingParams) 18m.A0C(parcel, ImagineEditCanvasParams.class), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, AbstractC1602L6v.A1X(parcel), AbstractC1603L6w.A1a(parcel), AbstractC1603L6w.A1a(parcel), 002.A0n(parcel.readInt()), 002.A0n(parcel.readInt()), AbstractC1603L6w.A1a(parcel), 18n.A1O(parcel), AbstractC1603L6w.A1a(parcel), AbstractC1602L6v.A1X(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 86:
                csz.A0n(parcel);
                barcode$DriverLicense = new FeedbackBadResultParams((ImagineSource) 18m.A0C(parcel, FeedbackBadResultParams.class), (ImagineGeneratedMedia) 18m.A0C(parcel, FeedbackBadResultParams.class), parcel.readFloat(), 18n.A1O(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 87:
                EnumC4242MHr enumC4242MHrValueOf = EnumC4242MHr.valueOf(ANR.A0p(parcel));
                String string116 = parcel.readString();
                String string117 = parcel.readString();
                String string118 = parcel.readString();
                String string119 = parcel.readString();
                if (string119.equals("NONE")) {
                    num9 = 0Rv.A00;
                } else if (string119.equals("CAPTURE_CONSENT")) {
                    num9 = 0Rv.A01;
                } else if (string119.equals("LIVE_CAPTURE")) {
                    num9 = 0Rv.A0C;
                } else if (string119.equals("EXTENDED_CAPTURE")) {
                    num9 = 0Rv.A0N;
                } else if (string119.equals("SWAP_ME_CONSENT")) {
                    num9 = 0Rv.A0Y;
                } else {
                    if (!string119.equals("VOICE_CLONING")) {
                        throw 001.A0O(string119);
                    }
                    num9 = 0Rv.A0j;
                }
                boolean zA1O16 = 18n.A1O(parcel);
                if (parcel.readInt() == 0) {
                    linkedHashMapA0m = null;
                } else {
                    int i83 = parcel.readInt();
                    linkedHashMapA0m = Dhg.A0m(i83);
                    for (int i84 = 0; i84 != i83; i84++) {
                        linkedHashMapA0m.put(parcel.readString(), parcel.readString());
                    }
                }
                String string120 = parcel.readString();
                String string121 = parcel.readString();
                boolean zA1O17 = 18n.A1O(parcel);
                boolean zA1O18 = 18n.A1O(parcel);
                boolean zA0n4 = 002.A0n(parcel.readInt());
                EnumC4245MHu enumC4245MHuValueOf = parcel.readInt() != 0 ? EnumC4245MHu.valueOf(parcel.readString()) : null;
                String string122 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                ImagineSource imagineSource3 = (ImagineSource) 18m.A0C(parcel, ImagineMEmuParams.class);
                boolean zA1O19 = 18n.A1O(parcel);
                boolean zA1O20 = 18n.A1O(parcel);
                boolean zA1O21 = 18n.A1O(parcel);
                MB2 mb2ValueOf = MB2.valueOf(parcel.readString());
                String string123 = parcel.readString();
                if (string123.equals("DEFAULT")) {
                    num10 = 0Rv.A00;
                } else {
                    if (!string123.equals("IG_LIKENESS_REDESIGN")) {
                        throw 001.A0O(string123);
                    }
                    num10 = 0Rv.A01;
                }
                barcode$DriverLicense = new ImagineMEmuParams(enumC4242MHrValueOf, enumC4245MHuValueOf, mb2ValueOf, imagineSource3, num9, num10, string116, string117, string118, string120, string121, string122, arrayListCreateStringArrayList2, linkedHashMapA0m, zA1O16, zA1O17, zA1O18, zA0n4, zA1O19, zA1O20, zA1O21, 18n.A1O(parcel), 18n.A1O(parcel), 18n.A1O(parcel), 18n.A1O(parcel), 18n.A1O(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 88:
                barcode$DriverLicense = ImageAspectRatio.valueOf(ANR.A0p(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 89:
                csz.A0n(parcel);
                barcode$DriverLicense = new ImagineEditParams(parcel.readInt() == 0 ? null : 4So.valueOf(parcel.readString()), (ImageAspectRatio) ImageAspectRatio.CREATOR.createFromParcel(parcel), EnumC4100MBu.valueOf(parcel.readString()), (ImagineFeature) ImagineFeature.CREATOR.createFromParcel(parcel), (ImagineSource) ImagineSource.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : (MediaEditParams) MediaEditParams.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : (PopoverParams) PopoverParams.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : (PromptParams) PromptParams.CREATOR.createFromParcel(parcel), (MetaAILoggingParams) 18m.A0C(parcel, ImagineEditParams.class), parcel.readInt() != 0 ? EnumC4132MDb.valueOf(parcel.readString()) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), 002.A0n(parcel.readInt()), AbstractC1602L6v.A1W(parcel), AbstractC1602L6v.A1X(parcel), AbstractC1602L6v.A1W(parcel), 18n.A1O(parcel), 18n.A1O(parcel), 18n.A1O(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 90:
                barcode$DriverLicense = ImagineFeature.valueOf(ANR.A0p(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 91:
                barcode$DriverLicense = ImagineSource.valueOf(ANR.A0p(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 92:
                barcode$DriverLicense = new MediaEditE2eeAttachment(AbstractC1603L6w.A0k(parcel), ANR.A0p(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readLong());
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 93:
                csz.A0n(parcel);
                Long lA0k5 = AbstractC1603L6w.A0k(parcel);
                MediaEditE2eeAttachment mediaEditE2eeAttachment = (MediaEditE2eeAttachment) MediaEditE2eeAttachment.CREATOR.createFromParcel(parcel);
                csz.A0o(mediaEditE2eeAttachment);
                barcode$DriverLicense = new MediaEditE2eeParams();
                barcode$DriverLicense.A01 = lA0k5;
                barcode$DriverLicense.A00 = mediaEditE2eeAttachment;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 94:
                String strA0p28 = ANR.A0p(parcel);
                String string124 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
                boolean z7 = parcel.readInt() != 0;
                String string125 = parcel.readString();
                Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(18n.A1O(parcel));
                String string126 = parcel.readString();
                Integer numA0m21 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                Integer numA0m22 = parcel.readInt() == 0 ? null : 4HW.A0m(parcel);
                String string127 = parcel.readString();
                if (string127.equals("EDIT_BACKDROP_PREGEN_IMAGE")) {
                    num11 = 0Rv.A00;
                } else if (string127.equals("EDIT_BACKDROP_INITIAL_PROMPT")) {
                    num11 = 0Rv.A01;
                } else if (string127.equals("V2V")) {
                    num11 = 0Rv.A0C;
                } else {
                    if (!string127.equals("OTHER")) {
                        throw 001.A0O(string127);
                    }
                    num11 = 0Rv.A0N;
                }
                String string128 = parcel.readString();
                if (string128.equals("IMAGINE")) {
                    num12 = 0Rv.A00;
                } else if (string128.equals("MEMU")) {
                    num12 = 0Rv.A01;
                } else {
                    if (!string128.equals("OTHER")) {
                        throw 001.A0O(string128);
                    }
                    num12 = 0Rv.A0C;
                }
                barcode$DriverLicense = new MediaEditParams(parcel.readInt() != 0 ? (MediaEditE2eeParams) MediaEditE2eeParams.CREATOR.createFromParcel(parcel) : null, boolValueOf2, numA0m21, numA0m22, num11, num12, strA0p28, string124, string125, string126, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), arrayListCreateStringArrayList3, z7, AbstractC1602L6v.A1W(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 95:
                csz.A0n(parcel);
                boolean zA1O22 = 18n.A1O(parcel);
                SpannableString spannableString = (SpannableString) parcel.readValue(PopoverParams.class.getClassLoader());
                csz.A0o(spannableString);
                barcode$DriverLicense = new PopoverParams();
                barcode$DriverLicense.A01 = zA1O22;
                barcode$DriverLicense.A00 = spannableString;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 96:
                barcode$DriverLicense = new PromptParams(ANR.A0p(parcel), parcel.readString(), parcel.readInt() != 0, AbstractC1602L6v.A1X(parcel), 18n.A1O(parcel), AbstractC1603L6w.A1a(parcel));
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 97:
                csz.A0n(parcel);
                ImagineSource imagineSource4 = (ImagineSource) 18m.A0C(parcel, ImaginePresetsIntentsArgs.class);
                String string129 = parcel.readString();
                4So r6 = parcel.readInt() == 0 ? null : 4So.valueOf(parcel.readString());
                boolean zA1O23 = 18n.A1O(parcel);
                String string130 = parcel.readString();
                long j6 = parcel.readLong();
                csz.A0n(imagineSource4);
                barcode$DriverLicense = new ImaginePresetsIntentsArgs();
                barcode$DriverLicense.A02 = imagineSource4;
                barcode$DriverLicense.A03 = string129;
                barcode$DriverLicense.A01 = r6;
                barcode$DriverLicense.A05 = zA1O23;
                barcode$DriverLicense.A04 = string130;
                barcode$DriverLicense.A00 = j6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 98:
                String strA0p29 = ANR.A0p(parcel);
                String string131 = parcel.readString();
                String string132 = parcel.readString();
                boolean zA1O24 = 18n.A1O(parcel);
                csz.A0n(strA0p29);
                csz.A0o(string131);
                barcode$DriverLicense = new CreatorAttribution();
                barcode$DriverLicense.A00 = strA0p29;
                barcode$DriverLicense.A01 = string131;
                barcode$DriverLicense.A02 = string132;
                barcode$DriverLicense.A03 = zA1O24;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            case 99:
                csz.A0n(parcel);
                ImagineError imagineError = (ImagineError) 18m.A0C(parcel, EditSuggestionResponse.Failure.class);
                csz.A0n(imagineError);
                barcode$DriverLicense = new EditSuggestionResponse.Failure();
                barcode$DriverLicense.A00 = imagineError;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (0BR.A00) {
                    return barcode$DriverLicense;
                }
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.$t) {
            case 0:
                return new Barcode$DriverLicense[i];
            case TonePalette.NEUTRAL /* 1 */:
                return new Barcode$PersonName[i];
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new Barcode$GeoPoint[i];
            case 3:
                return new Barcode$Sms[i];
            case 4:
                return new Barcode$Phone[i];
            case 5:
                return new Barcode$WiFi[i];
            case 6:
                return new Barcode$UrlBookmark[i];
            case 7:
                return new zza[i];
            case 8:
                return new FaceParcel[i];
            case 9:
                return new zzf[i];
            case 10:
                return new LandmarkParcel[i];
            case 11:
                return new zzas[i];
            case 12:
                return new zzbj[i];
            case 13:
                return new zzbu[i];
            case 14:
                return new zzb[i];
            case 15:
                return new zzcj[i];
            case 16:
                return new zzcl[i];
            case 17:
                return new zzgp[i];
            case 18:
                return new zzhf[i];
            case 19:
                return new zzhg[i];
            case 20:
                return new zzhu[i];
            case 21:
                return new zzk[i];
            case 22:
                return new zzn[i];
            case 23:
                return new ReviewInfo[i];
            case 24:
                return new zzm[i];
            case 25:
                return new ClipsMask[i];
            case 26:
                return new ArenaFeedback[i];
            case 27:
                return new ArenaCategoryRef[i];
            case 28:
                return new ArenaEvent[i];
            case 29:
                return new ArenaEventKind$Ugc[i];
            case 30:
                return new ArenaMarket[i];
            case 31:
                return new ArenaMarketGroup[i];
            case 32:
                return new ArenaMarketGroupSelectorContent[i];
            case 33:
                return new ArenaMarketGroupSelectorMarket[i];
            case 34:
                return new ArenaMarketOutcome[i];
            case 35:
                return new ArenaSocialPost[i];
            case 36:
                return new ArenaMarketGroupSelection[i];
            case 37:
                return new ArenaMarketGroupSelector[i];
            case 38:
                return new ArenaMarketGroupSelectorChoice[i];
            case 39:
                return new ArenaMarketGroupSelectorDimension[i];
            case 40:
                return new ArenaMarketGroupSelectorOption[i];
            case 41:
                return new ArenaFriendPosition[i];
            case 42:
                return new ArenaUserIdentity[i];
            case 43:
                return new ArenaEmojiReactionCount[i];
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                return new ArenaEmojiReactionState[i];
            case 45:
                return new ArenaAttachedPhoto[i];
            case 46:
                return new ArenaGifAttachment[i];
            case 47:
                return new ArenaTake[i];
            case 48:
                return new ArenaTakeAuthorRep[i];
            case 49:
                return new ArenaTakeMarketContext[i];
            case 50:
                return new ArenaTakeOutcomePreview[i];
            case 51:
                return new ArenaTakePositionTotals[i];
            case 52:
                return new ArenaTakeTicket[i];
            case 53:
                return new ArenaTakeTrade[i];
            case 54:
                return new ArenaUpvoteState[i];
            case 55:
                return new CustomDeviceInfo.MockDevice[i];
            case 56:
                return new CustomDeviceInfo.WiredDevice[i];
            case 57:
                return new DeviceRecord[i];
            case 58:
                return new AttachmentCounter[i];
            case 59:
                return new BugReportAttachment[i];
            case 60:
                return new BugReportAttachmentMediaSource[i];
            case 61:
                return new BugReportAttachmentResult.Failed[i];
            case 62:
                return new BugReportAttachmentResult.Skipped[i];
            case 63:
                return new BugReportAttachmentResult.Success[i];
            case 64:
                return new CdsBottomSheetDimmingBehaviour.Default[i];
            case 65:
                return new CdsBottomSheetDimmingBehaviour.FixedAlpha[i];
            case 66:
                return new CdsBottomSheetTopSpan.Dp[i];
            case 67:
                return new CdsBottomSheetTopSpan.ScreenPercent[i];
            case 68:
                return new CdsOpenScreenConfig.BottomSheetMargins[i];
            case 69:
                return new EmptyArgs[i];
            case 70:
                return new C2PAMetadata[i];
            case 71:
                return new IPTCMetadata[i];
            case 72:
                return new ProvenanceMetadata[i];
            case 73:
                return new AiStudioHomeParams[i];
            case 74:
                return new MetaAIButtonDemoArgs[i];
            case 75:
                return new UnifiedResponsePlaygroundDemoArgs[i];
            case 76:
                return new CanvasCameraRollParams[i];
            case 77:
                return new EntrypointContextParams[i];
            case 78:
                return new ImagineCanvasImage[i];
            case 79:
                return new ImagineCanvasParams[i];
            case 80:
                return new ImagineCreateParams[i];
            case 81:
                return new MEmuClientInteractionParams[i];
            case 82:
                return new PromptSummaryData[i];
            case 83:
                return new StoryPromptMetadata[i];
            case 84:
                return new EditCanvasMediaParams[i];
            case 85:
                return new ImagineEditCanvasParams[i];
            case 86:
                return new FeedbackBadResultParams[i];
            case 87:
                return new ImagineMEmuParams[i];
            case 88:
                return new ImageAspectRatio[i];
            case 89:
                return new ImagineEditParams[i];
            case 90:
                return new ImagineFeature[i];
            case 91:
                return new ImagineSource[i];
            case 92:
                return new MediaEditE2eeAttachment[i];
            case 93:
                return new MediaEditE2eeParams[i];
            case 94:
                return new MediaEditParams[i];
            case 95:
                return new PopoverParams[i];
            case 96:
                return new PromptParams[i];
            case 97:
                return new ImaginePresetsIntentsArgs[i];
            case 98:
                return new CreatorAttribution[i];
            case 99:
                return new EditSuggestionResponse.Failure[i];
            default:
                return new Object[0];
        }
    }
}
