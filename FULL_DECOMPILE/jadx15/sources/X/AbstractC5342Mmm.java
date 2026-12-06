package X;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.CreatorAttribution;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mmm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC5342Mmm {
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final C4840McX A00(InterfaceC6815NWk interfaceC6815NWk, ImageAspectRatio imageAspectRatio, String str, String str2, String str3, String str4, 02y r26) throws 0Up {
        String uri;
        Object next;
        ImageAspectRatio imageAspectRatio2 = imageAspectRatio;
        02y r19 = r26;
        InterfaceC6987NbG interfaceC6987NbGBxD = interfaceC6815NWk.BxD();
        if (interfaceC6987NbGBxD == null || (uri = interfaceC6987NbGBxD.getUri()) == null) {
            return null;
        }
        String strBwa = interfaceC6987NbGBxD.Bwa();
        if (strBwa == null) {
            strBwa = "";
        }
        String strCuN = interfaceC6987NbGBxD.CuN();
        String strCsh = interfaceC6987NbGBxD.Csh();
        MCF mcfA02 = A02(interfaceC6987NbGBxD.CBm());
        String strBxE = interfaceC6987NbGBxD.BxE();
        Iterator it = MGL.A00.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!csz.areEqual(((MGL) next).value, strBxE));
        MGL mgl = (MGL) next;
        if (mgl == null) {
            mgl = MGL.IMAGINE;
        }
        if (r26 == null) {
            EnumC4178MEw enumC4178MEwCBm = interfaceC6987NbGBxD.CBm();
            if (imageAspectRatio == null) {
                imageAspectRatio2 = ImageAspectRatio.SQUARE;
            }
            r19 = A0B(enumC4178MEwCBm, imageAspectRatio2);
        }
        return new C4840McX(null, null, mcfA02, mgl, strBwa, uri, str, strCuN, strCsh, str2, null, uri, str3, str4, r19, false);
    }

    public static final C5160Mhz A01(InterfaceC6979Nb8 interfaceC6979Nb8) {
        String strD1y = interfaceC6979Nb8.D1y();
        if (strD1y == null) {
            strD1y = "";
        }
        String strClL = interfaceC6979Nb8.ClL();
        if (strClL == null) {
            strClL = "";
        }
        return new C5160Mhz(null, 0Rv.A00, strD1y, strClL, interfaceC6979Nb8.ClO(), interfaceC6979Nb8.Bwv(), String.valueOf(interfaceC6979Nb8.CBl()), String.valueOf(interfaceC6979Nb8.BzY()), interfaceC6979Nb8.ClU(), 7Bt.A0v(interfaceC6979Nb8.BZk()));
    }

    public static final MCF A02(EnumC4178MEw enumC4178MEw) {
        if (enumC4178MEw != null) {
            int iOrdinal = enumC4178MEw.ordinal();
            if (iOrdinal == 5) {
                return MCF.IMAGE;
            }
            if (iOrdinal == 2) {
                return MCF.FLASH_IMAGE;
            }
            if (iOrdinal == 11) {
                return MCF.VIDEO;
            }
            if (iOrdinal == 10) {
                return MCF.UPLOADED_IMAGE;
            }
            if (iOrdinal == 3) {
                return MCF.FLASH_RECAP_VIDEO;
            }
        }
        return MCF.UNKNOWN;
    }

    public static final ImagineError.GraphQLFailure A03(Throwable th) {
        csz.A0n(th);
        ImagineError.GraphQLFailure graphQLFailure = new ImagineError.GraphQLFailure();
        graphQLFailure.A00 = th;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return graphQLFailure;
    }

    public static final ImagineError A04(MJA mja) {
        ImagineError imagineError;
        csz.A0n(mja);
        if (mja instanceof C4017M8o) {
            ImagineError.InvalidResponse invalidResponse = new ImagineError.InvalidResponse();
            invalidResponse.A00 = null;
            imagineError = invalidResponse;
        } else {
            Throwable th = ((C4016M8n) mja).A00;
            ImagineError.GraphQLFailure graphQLFailure = new ImagineError.GraphQLFailure();
            graphQLFailure.A00 = th;
            imagineError = graphQLFailure;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return imagineError;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    public static final ImagineGeneratedMedia A05(MGL mgl, InterfaceC6815NWk interfaceC6815NWk, ImageAspectRatio imageAspectRatio, Boolean bool, String str, String str2, String str3, String str4, String str5, 02y r35) throws 0Up {
        String uri;
        boolean zE11;
        String strD5X;
        Object next;
        ImageAspectRatio imageAspectRatio2 = imageAspectRatio;
        02y r24 = r35;
        csz.A0o(str);
        InterfaceC6987NbG interfaceC6987NbGBxD = interfaceC6815NWk.BxD();
        if (interfaceC6987NbGBxD == null || (uri = interfaceC6987NbGBxD.getUri()) == null) {
            return null;
        }
        if (interfaceC6987NbGBxD.Dmg()) {
            zE11 = interfaceC6987NbGBxD.E11();
        } else if (interfaceC6987NbGBxD.Csh() != null) {
            zE11 = true;
            if (interfaceC6987NbGBxD.CuN() == null) {
                zE11 = false;
            }
        } else {
            zE11 = false;
        }
        String strBwa = interfaceC6987NbGBxD.Bwa();
        if (strBwa == null) {
            strBwa = "";
        }
        InterfaceC6987NbG interfaceC6987NbGBxD2 = interfaceC6815NWk.BxD();
        if (interfaceC6987NbGBxD2 == null || (strD5X = interfaceC6987NbGBxD2.D5X()) == null) {
            strD5X = str;
        }
        String strCuN = interfaceC6987NbGBxD.CuN();
        String strCsh = interfaceC6987NbGBxD.Csh();
        MCF mcfA02 = A02(interfaceC6987NbGBxD.CBm());
        if (r35 == null) {
            EnumC4178MEw enumC4178MEwCBm = interfaceC6987NbGBxD.CBm();
            if (imageAspectRatio == null) {
                imageAspectRatio2 = ImageAspectRatio.SQUARE;
            }
            r24 = A0B(enumC4178MEwCBm, imageAspectRatio2);
        }
        String strBxE = interfaceC6987NbGBxD.BxE();
        Iterator it = MGL.A00.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!csz.areEqual(((MGL) next).value, strBxE));
        MGL mgl2 = (MGL) next;
        if (mgl2 == null) {
            mgl2 = mgl == null ? MGL.IMAGINE : mgl;
        }
        String strDQv = interfaceC6987NbGBxD.DQv();
        String strBiK = interfaceC6987NbGBxD.BiK();
        InterfaceC6814NWj interfaceC6814NWjBgA = interfaceC6987NbGBxD.BgA();
        return new ImagineGeneratedMedia(mcfA02, mgl2, null, null, null, bool, uri, strBwa, strD5X, str2, strCuN, strCsh, str3, str4, strDQv, strBiK, str5, null, interfaceC6814NWjBgA != null ? interfaceC6814NWjBgA.DEw() : null, 001.A0z(), r24, zE11, false);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c A[PHI: r0
      0x001c: PHI (r0v1 java.lang.String) = (r0v0 java.lang.String), (r0v37 java.lang.String) binds: [B:8:0x0012, B:10:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0125  */
    /* JADX WARN: Code duplicated, block: B:64:0x012b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0133  */
    /* JADX WARN: Code duplicated, block: B:68:0x0136  */
    /* JADX WARN: Code duplicated, block: B:70:0x013c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0147 A[PHI: r3
      0x0147: PHI (r3v4 java.lang.String) = (r3v3 java.lang.String), (r3v6 java.lang.String) binds: [B:69:0x013a, B:71:0x0145] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x0162  */
    /* JADX WARN: Code duplicated, block: B:75:0x0164  */
    /* JADX WARN: Code duplicated, block: B:80:0x016d A[PHI: r11 r16
      0x016d: PHI (r11v3 X.NZo) = (r11v2 X.NZo), (r11v9 X.NZo) binds: [B:78:0x0169, B:41:0x00bc] A[DONT_GENERATE, DONT_INLINE]
      0x016d: PHI (r16v1 java.lang.String) = (r16v0 java.lang.String), (r16v4 java.lang.String) binds: [B:78:0x0169, B:41:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x0170  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b4  */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x013c, please report this as an issue */
    public static final ImagineSuggestion A06(InterfaceC6990NbJ interfaceC6990NbJ) {
        String str;
        boolean zE11;
        Object next;
        MCF mcf;
        Object next2;
        CreatorAttribution creatorAttribution;
        SuggestionsPromptMetadata suggestionsPromptMetadata;
        InterfaceC6897NZo interfaceC6897NZoDQE;
        String id;
        Long lA0A;
        String id2;
        String id3;
        String strDFP;
        boolean z;
        String strCYt;
        String strDQx;
        String strClO = interfaceC6990NbJ.ClO();
        if (strClO == null && (strClO = interfaceC6990NbJ.ClL()) == null) {
            return null;
        }
        String strD1z = interfaceC6990NbJ.D1z();
        if (strD1z == null) {
            strD1z = interfaceC6990NbJ.D1y();
            str = strClO;
            if (strD1z != null) {
                str = strD1z;
            }
        } else {
            str = strD1z;
        }
        if (interfaceC6990NbJ.Dmg()) {
            zE11 = interfaceC6990NbJ.E11();
        } else if (interfaceC6990NbJ.CHb() != null) {
            zE11 = true;
            if (interfaceC6990NbJ.CHc() == null) {
                zE11 = false;
            }
        } else {
            zE11 = false;
        }
        String strBwv = interfaceC6990NbJ.Bwv();
        if (interfaceC6990NbJ.CBl() == null) {
            mcf = MCF.IMAGE;
        } else {
            String strValueOf = String.valueOf(interfaceC6990NbJ.CBl());
            Iterator it = MCF.A00.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC1601L6u.A1a((MCF) next, strValueOf));
            mcf = (MCF) next;
            if (mcf == null) {
                mcf = MCF.UNKNOWN;
            }
        }
        String strValueOf2 = String.valueOf(interfaceC6990NbJ.BzY());
        Iterator it2 = MC4.A00.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!strValueOf2.equals(next2.toString()));
        MC4 mc4 = (MC4) next2;
        if (mc4 == null) {
            mc4 = MC4.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        }
        String strCHb = interfaceC6990NbJ.CHb();
        String strCHc = interfaceC6990NbJ.CHc();
        InterfaceC6808NWd interfaceC6808NWdBOy = interfaceC6990NbJ.BOy();
        if (interfaceC6808NWdBOy != null) {
            InterfaceC6929NaK interfaceC6929NaKAG5 = interfaceC6808NWdBOy.AG5();
            String id4 = interfaceC6929NaKAG5.getId();
            creatorAttribution = null;
            if (id4 != null && (strDQx = interfaceC6929NaKAG5.DQx()) != null) {
                String strCkj = interfaceC6929NaKAG5.Ckj();
                boolean zE7E = interfaceC6929NaKAG5.E7E();
                creatorAttribution = new CreatorAttribution();
                creatorAttribution.A00 = id4;
                creatorAttribution.A01 = strDQx;
                creatorAttribution.A02 = strCkj;
                creatorAttribution.A03 = zE7E;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        } else {
            creatorAttribution = null;
        }
        InterfaceC6809NWe interfaceC6809NWeD9V = interfaceC6990NbJ.D9V();
        if (interfaceC6809NWeD9V != null) {
            NZ5 nz5AG6 = interfaceC6809NWeD9V.AG6();
            String str2 = (String) QJb.A0y(nz5AG6.DCH());
            InterfaceC6930NaL interfaceC6930NaLD9Y = nz5AG6.D9Y();
            String strCkj2 = null;
            if (interfaceC6930NaLD9Y != null) {
                interfaceC6897NZoDQE = interfaceC6930NaLD9Y.DQE();
                if (interfaceC6897NZoDQE != null) {
                    id = interfaceC6897NZoDQE.getId();
                }
                strCYt = interfaceC6930NaLD9Y.CYt();
                if (strCYt != null) {
                    lA0A = 39F.A0A(strCYt);
                } else {
                    lA0A = null;
                    if (interfaceC6930NaLD9Y == null) {
                        id2 = null;
                    }
                    if (id2 == null || str2 == null || !QJX.A19(str2)) {
                        if (interfaceC6930NaLD9Y != null) {
                            id3 = interfaceC6930NaLD9Y.getId();
                        } else {
                            id3 = null;
                        }
                        if (str2 != null || !(!QJX.A19(str2))) {
                            str2 = null;
                        }
                        if (interfaceC6930NaLD9Y != null) {
                            strDFP = interfaceC6930NaLD9Y.DFP();
                        } else {
                            strDFP = null;
                        }
                        if (interfaceC6897NZoDQE != null) {
                            strCkj2 = interfaceC6897NZoDQE.Ckj();
                            z = interfaceC6897NZoDQE.E7E();
                        }
                        suggestionsPromptMetadata = new SuggestionsPromptMetadata();
                        suggestionsPromptMetadata.A04 = id3;
                        suggestionsPromptMetadata.A00 = lA0A;
                        suggestionsPromptMetadata.A02 = id;
                        suggestionsPromptMetadata.A05 = str2;
                        suggestionsPromptMetadata.A01 = strDFP;
                        suggestionsPromptMetadata.A06 = z;
                        suggestionsPromptMetadata.A03 = strCkj2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        suggestionsPromptMetadata = null;
                    }
                }
                id2 = interfaceC6930NaLD9Y.getId();
                if (id2 == null) {
                    if (interfaceC6930NaLD9Y != null) {
                        id3 = interfaceC6930NaLD9Y.getId();
                    } else {
                        id3 = null;
                    }
                    if (str2 != null) {
                        str2 = null;
                    } else {
                        str2 = null;
                    }
                    if (interfaceC6930NaLD9Y != null) {
                        strDFP = interfaceC6930NaLD9Y.DFP();
                    } else {
                        strDFP = null;
                    }
                    if (interfaceC6897NZoDQE != null) {
                        strCkj2 = interfaceC6897NZoDQE.Ckj();
                        if (interfaceC6897NZoDQE.E7E()) {
                        }
                    }
                    suggestionsPromptMetadata = new SuggestionsPromptMetadata();
                    suggestionsPromptMetadata.A04 = id3;
                    suggestionsPromptMetadata.A00 = lA0A;
                    suggestionsPromptMetadata.A02 = id;
                    suggestionsPromptMetadata.A05 = str2;
                    suggestionsPromptMetadata.A01 = strDFP;
                    suggestionsPromptMetadata.A06 = z;
                    suggestionsPromptMetadata.A03 = strCkj2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    if (interfaceC6930NaLD9Y != null) {
                        id3 = interfaceC6930NaLD9Y.getId();
                    } else {
                        id3 = null;
                    }
                    if (str2 != null) {
                        str2 = null;
                    } else {
                        str2 = null;
                    }
                    if (interfaceC6930NaLD9Y != null) {
                        strDFP = interfaceC6930NaLD9Y.DFP();
                    } else {
                        strDFP = null;
                    }
                    if (interfaceC6897NZoDQE != null) {
                        strCkj2 = interfaceC6897NZoDQE.Ckj();
                        if (interfaceC6897NZoDQE.E7E()) {
                        }
                    }
                    suggestionsPromptMetadata = new SuggestionsPromptMetadata();
                    suggestionsPromptMetadata.A04 = id3;
                    suggestionsPromptMetadata.A00 = lA0A;
                    suggestionsPromptMetadata.A02 = id;
                    suggestionsPromptMetadata.A05 = str2;
                    suggestionsPromptMetadata.A01 = strDFP;
                    suggestionsPromptMetadata.A06 = z;
                    suggestionsPromptMetadata.A03 = strCkj2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            } else {
                interfaceC6897NZoDQE = null;
            }
            id = null;
            if (interfaceC6930NaLD9Y != null) {
                strCYt = interfaceC6930NaLD9Y.CYt();
                if (strCYt != null) {
                    lA0A = 39F.A0A(strCYt);
                } else {
                    lA0A = null;
                    if (interfaceC6930NaLD9Y == null) {
                        id2 = null;
                    }
                }
                id2 = interfaceC6930NaLD9Y.getId();
            } else {
                lA0A = null;
                if (interfaceC6930NaLD9Y == null) {
                    id2 = null;
                } else {
                    id2 = interfaceC6930NaLD9Y.getId();
                }
            }
            if (id2 == null) {
                if (interfaceC6930NaLD9Y != null) {
                    id3 = interfaceC6930NaLD9Y.getId();
                } else {
                    id3 = null;
                }
                if (str2 != null) {
                    str2 = null;
                } else {
                    str2 = null;
                }
                if (interfaceC6930NaLD9Y != null) {
                    strDFP = interfaceC6930NaLD9Y.DFP();
                } else {
                    strDFP = null;
                }
                if (interfaceC6897NZoDQE != null) {
                    strCkj2 = interfaceC6897NZoDQE.Ckj();
                    if (interfaceC6897NZoDQE.E7E()) {
                    }
                }
                suggestionsPromptMetadata = new SuggestionsPromptMetadata();
                suggestionsPromptMetadata.A04 = id3;
                suggestionsPromptMetadata.A00 = lA0A;
                suggestionsPromptMetadata.A02 = id;
                suggestionsPromptMetadata.A05 = str2;
                suggestionsPromptMetadata.A01 = strDFP;
                suggestionsPromptMetadata.A06 = z;
                suggestionsPromptMetadata.A03 = strCkj2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                if (interfaceC6930NaLD9Y != null) {
                    id3 = interfaceC6930NaLD9Y.getId();
                } else {
                    id3 = null;
                }
                if (str2 != null) {
                    str2 = null;
                } else {
                    str2 = null;
                }
                if (interfaceC6930NaLD9Y != null) {
                    strDFP = interfaceC6930NaLD9Y.DFP();
                } else {
                    strDFP = null;
                }
                if (interfaceC6897NZoDQE != null) {
                    strCkj2 = interfaceC6897NZoDQE.Ckj();
                    if (interfaceC6897NZoDQE.E7E()) {
                    }
                }
                suggestionsPromptMetadata = new SuggestionsPromptMetadata();
                suggestionsPromptMetadata.A04 = id3;
                suggestionsPromptMetadata.A00 = lA0A;
                suggestionsPromptMetadata.A02 = id;
                suggestionsPromptMetadata.A05 = str2;
                suggestionsPromptMetadata.A01 = strDFP;
                suggestionsPromptMetadata.A06 = z;
                suggestionsPromptMetadata.A03 = strCkj2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        } else {
            suggestionsPromptMetadata = null;
        }
        boolean zBX1 = interfaceC6990NbJ.DlO() ? interfaceC6990NbJ.BX1() : false;
        EnumC4205MFx enumC4205MFxClZ = interfaceC6990NbJ.ClZ();
        if (enumC4205MFxClZ == null) {
            enumC4205MFxClZ = EnumC4205MFx.SUGGESTED;
        }
        String strClU = interfaceC6990NbJ.ClU();
        EnumC4160MEe enumC4160MEeBZk = interfaceC6990NbJ.BZk();
        String string = enumC4160MEeBZk != null ? enumC4160MEeBZk.toString() : null;
        String strA0f = 18l.A0f();
        ImagineSuggestion imagineSuggestion = new ImagineSuggestion();
        imagineSuggestion.A09 = strClO;
        imagineSuggestion.A05 = str;
        imagineSuggestion.A08 = strBwv;
        imagineSuggestion.A03 = mc4;
        imagineSuggestion.A01 = mcf;
        imagineSuggestion.A0E = zE11;
        imagineSuggestion.A0B = strCHb;
        imagineSuggestion.A0C = strCHc;
        imagineSuggestion.A02 = creatorAttribution;
        imagineSuggestion.A04 = suggestionsPromptMetadata;
        imagineSuggestion.A0D = zBX1;
        imagineSuggestion.A07 = strA0f;
        imagineSuggestion.A00 = enumC4205MFxClZ;
        imagineSuggestion.A0A = strClU;
        imagineSuggestion.A06 = string;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return imagineSuggestion;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final String A07(ImageAspectRatio imageAspectRatio) throws 0Up {
        int iA07 = 7Br.A07(imageAspectRatio, 0);
        if (iA07 == 1) {
            return "SQUARE";
        }
        if (iA07 == 0) {
            return "VERTICAL";
        }
        if (iA07 == 2) {
            return "LANDSCAPE";
        }
        throw 18k.A1A();
    }

    public static final List A08(InterfaceC6819NWo interfaceC6819NWo) {
        ImmutableList immutableListBu2 = interfaceC6819NWo.Bu2();
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = immutableListBu2.iterator();
        while (it.hasNext()) {
            ImagineSuggestion imagineSuggestionA06 = A06(((InterfaceC6818NWn) it.next()).AFy());
            if (imagineSuggestionA06 != null) {
                arrayListA0z.add(imagineSuggestionA06);
            }
        }
        return arrayListA0z;
    }

    public static final List A09(InterfaceC6948Nad interfaceC6948Nad) {
        ImmutableList immutableListCBt = interfaceC6948Nad.CBt();
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = immutableListCBt.iterator();
        while (it.hasNext()) {
            ImagineSuggestion imagineSuggestionA06 = A06(((InterfaceC6820NWp) it.next()).AFy());
            if (imagineSuggestionA06 != null) {
                arrayListA0z.add(imagineSuggestionA06);
            }
        }
        return arrayListA0z;
    }

    public static final List A0A(InterfaceC6948Nad interfaceC6948Nad) {
        ImmutableList immutableListDCT = interfaceC6948Nad.DCT();
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = immutableListDCT.iterator();
        while (it.hasNext()) {
            ImagineSuggestion imagineSuggestionA06 = A06(((InterfaceC6821NWq) it.next()).AFy());
            if (imagineSuggestionA06 != null) {
                arrayListA0z.add(imagineSuggestionA06);
            }
        }
        return arrayListA0z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final 02y A0B(EnumC4178MEw enumC4178MEw, ImageAspectRatio imageAspectRatio) throws 0Up {
        int iA0L = Dhi.A0L(enumC4178MEw);
        int iOrdinal = imageAspectRatio.ordinal();
        if (iA0L == 2) {
            if (iOrdinal == 1) {
                return ImagineNetworkService.A0B;
            }
            if (iOrdinal == 0) {
                return ImagineNetworkService.A0A;
            }
            if (iOrdinal == 2) {
                return ImagineNetworkService.A09;
            }
            throw 18k.A1A();
        }
        if (iOrdinal == 1) {
            return ImagineNetworkService.A0E;
        }
        if (iOrdinal == 0) {
            return ImagineNetworkService.A0D;
        }
        if (iOrdinal == 2) {
            return ImagineNetworkService.A0C;
        }
        throw 18k.A1A();
    }

    public static void A0C(GraphQlCallInput graphQlCallInput, ImageAspectRatio imageAspectRatio) {
        graphQlCallInput.A0F("client_mutation_id", 05f.A00().toString());
        graphQlCallInput.A0F("orientation", A07(imageAspectRatio));
    }

    public static void A0D(AbstractCollection abstractCollection, Iterator it) {
        InterfaceC6948Nad interfaceC6948Nad = (InterfaceC6948Nad) it.next();
        abstractCollection.add(new SpotlightItem(interfaceC6948Nad.DJW(), interfaceC6948Nad.DBP(), A09(interfaceC6948Nad), A0A(interfaceC6948Nad), interfaceC6948Nad.D3J()));
    }
}
