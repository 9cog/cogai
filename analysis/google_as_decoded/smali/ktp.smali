.class public final Lktp;
.super Lkrr;
.source "PG"


# instance fields
.field private activationOptions:Lksv;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private allowMultipleUsersPerObject:Ljava/lang/Boolean;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private appLinkData:Lksy;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private boardingAndSeatingPolicy:Lkte;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private callbackOptions:Lktf;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private classTemplateInfo:Lkti;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private countryCode:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field public destination:Lksx;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private enableSmartTap:Ljava/lang/Boolean;
    .annotation runtime Lksp;
    .end annotation
.end field

.field public flightHeader:Lktq;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private flightStatus:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private generatedBarcodeParts:Ljava/util/List;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private generatedBarcodeType:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private heroImage:Lktw;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private hexBackgroundColor:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private hideBarcode:Ljava/lang/Boolean;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private homepageUri:Lkuv;
    .annotation runtime Lksp;
    .end annotation
.end field

.field public id:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private imageModulesData:Ljava/util/List;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private infoModuleData:Lktz;
    .annotation runtime Lksp;
    .end annotation
.end field

.field public issuerName:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private kind:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private languageOverride:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private linksModuleData:Lkub;
    .annotation runtime Lksp;
    .end annotation
.end field

.field public localBoardingDateTime:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private localEstimatedOrActualArrivalDateTime:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private localEstimatedOrActualDepartureDateTime:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private localGateClosingDateTime:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private localScheduledArrivalDateTime:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field public localScheduledDepartureDateTime:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private localizedIssuerName:Lkud;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private localizedSaveToAndroidPayPreviewMessage:Lkud;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private locations:Ljava/util/List;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private merchantLocations:Ljava/util/List;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private messages:Ljava/util/List;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private multipleDevicesAndHoldersAllowedStatus:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private notifyPreference:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field public origin:Lksx;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private redemptionIssuers:Ljava/util/List;
    .annotation runtime Lkrt;
    .end annotation

    .annotation runtime Lksp;
    .end annotation
.end field

.field private review:Lkuj;
    .annotation runtime Lksp;
    .end annotation
.end field

.field public reviewStatus:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private saveToAndroidPayPreviewMessage:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private securityAnimation:Lkuq;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private smartTapAuthenticationRequired:Ljava/lang/Boolean;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private smartTapEncryptionRequired:Ljava/lang/Boolean;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private smartTapRedemptionValueGenerationParams:Lkur;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private textModulesData:Ljava/util/List;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private validRedemptionIdentifierRegex:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private valueAddedModuleData:Ljava/util/List;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private version:Ljava/lang/Long;
    .annotation runtime Lkrt;
    .end annotation

    .annotation runtime Lksp;
    .end annotation
.end field

.field private viewUnlockRequirement:Ljava/lang/String;
    .annotation runtime Lksp;
    .end annotation
.end field

.field private wordMark:Lktw;
    .annotation runtime Lksp;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lktt;

    .line 2
    .line 3
    invoke-static {v0}, Lkse;->e(Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    const-class v0, Lktx;

    .line 7
    .line 8
    invoke-static {v0}, Lkse;->e(Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    const-class v0, Lkua;

    .line 12
    .line 13
    invoke-static {v0}, Lkse;->e(Ljava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    const-class v0, Lkue;

    .line 17
    .line 18
    invoke-static {v0}, Lkse;->e(Ljava/lang/Class;)V

    .line 19
    .line 20
    .line 21
    const-class v0, Lkuf;

    .line 22
    .line 23
    invoke-static {v0}, Lkse;->e(Ljava/lang/Class;)V

    .line 24
    .line 25
    .line 26
    const-class v0, Lkus;

    .line 27
    .line 28
    invoke-static {v0}, Lkse;->e(Ljava/lang/Class;)V

    .line 29
    .line 30
    .line 31
    const-class v0, Lkuw;

    .line 32
    .line 33
    invoke-static {v0}, Lkse;->e(Ljava/lang/Class;)V

    .line 34
    .line 35
    .line 36
    return-void
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lkrr;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final bridge synthetic a()Lkrr;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lktp;->e()Lktp;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final bridge synthetic b()Lkso;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lktp;->e()Lktp;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final synthetic c(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lkrr;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lktp;->e()Lktp;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final e()Lktp;
    .locals 0

    .line 1
    invoke-super {p0}, Lkrr;->a()Lkrr;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lktp;

    .line 6
    .line 7
    return-object p0
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
