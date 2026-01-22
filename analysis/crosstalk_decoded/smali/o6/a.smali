.class public final enum Lo6/a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo6/a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lo6/a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Ls7/a;

.field private static final synthetic $VALUES:[Lo6/a;

.field public static final enum ALL_FORMATS:Lo6/a;

.field public static final enum AZTEC:Lo6/a;

.field public static final enum CODABAR:Lo6/a;

.field public static final enum CODE_128:Lo6/a;

.field public static final enum CODE_39:Lo6/a;

.field public static final enum CODE_93:Lo6/a;

.field public static final Companion:Lo6/a$a;

.field public static final enum DATA_MATRIX:Lo6/a;

.field public static final enum EAN_13:Lo6/a;

.field public static final enum EAN_8:Lo6/a;

.field public static final enum ITF:Lo6/a;

.field public static final enum PDF417:Lo6/a;

.field public static final enum QR_CODE:Lo6/a;

.field public static final enum UNKNOWN:Lo6/a;

.field public static final enum UPC_A:Lo6/a;

.field public static final enum UPC_E:Lo6/a;


# instance fields
.field private final intValue:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lo6/a;

    const-string v1, "UNKNOWN"

    const/4 v2, 0x0

    const/4 v3, -0x1

    invoke-direct {v0, v1, v2, v3}, Lo6/a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/a;->UNKNOWN:Lo6/a;

    new-instance v0, Lo6/a;

    const-string v1, "ALL_FORMATS"

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3, v2}, Lo6/a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/a;->ALL_FORMATS:Lo6/a;

    new-instance v0, Lo6/a;

    const-string v1, "CODE_128"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2, v3}, Lo6/a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/a;->CODE_128:Lo6/a;

    new-instance v0, Lo6/a;

    const-string v1, "CODE_39"

    const/4 v3, 0x3

    invoke-direct {v0, v1, v3, v2}, Lo6/a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/a;->CODE_39:Lo6/a;

    new-instance v0, Lo6/a;

    const-string v1, "CODE_93"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2, v2}, Lo6/a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/a;->CODE_93:Lo6/a;

    new-instance v0, Lo6/a;

    const-string v1, "CODABAR"

    const/4 v2, 0x5

    const/16 v3, 0x8

    invoke-direct {v0, v1, v2, v3}, Lo6/a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/a;->CODABAR:Lo6/a;

    new-instance v0, Lo6/a;

    const-string v1, "DATA_MATRIX"

    const/4 v2, 0x6

    const/16 v4, 0x10

    invoke-direct {v0, v1, v2, v4}, Lo6/a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/a;->DATA_MATRIX:Lo6/a;

    new-instance v0, Lo6/a;

    const-string v1, "EAN_13"

    const/4 v2, 0x7

    const/16 v4, 0x20

    invoke-direct {v0, v1, v2, v4}, Lo6/a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/a;->EAN_13:Lo6/a;

    new-instance v0, Lo6/a;

    const-string v1, "EAN_8"

    const/16 v2, 0x40

    invoke-direct {v0, v1, v3, v2}, Lo6/a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/a;->EAN_8:Lo6/a;

    new-instance v0, Lo6/a;

    const-string v1, "ITF"

    const/16 v2, 0x9

    const/16 v3, 0x80

    invoke-direct {v0, v1, v2, v3}, Lo6/a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/a;->ITF:Lo6/a;

    new-instance v0, Lo6/a;

    const-string v1, "QR_CODE"

    const/16 v2, 0xa

    const/16 v3, 0x100

    invoke-direct {v0, v1, v2, v3}, Lo6/a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/a;->QR_CODE:Lo6/a;

    new-instance v0, Lo6/a;

    const-string v1, "UPC_A"

    const/16 v2, 0xb

    const/16 v3, 0x200

    invoke-direct {v0, v1, v2, v3}, Lo6/a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/a;->UPC_A:Lo6/a;

    new-instance v0, Lo6/a;

    const-string v1, "UPC_E"

    const/16 v2, 0xc

    const/16 v3, 0x400

    invoke-direct {v0, v1, v2, v3}, Lo6/a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/a;->UPC_E:Lo6/a;

    new-instance v0, Lo6/a;

    const-string v1, "PDF417"

    const/16 v2, 0xd

    const/16 v3, 0x800

    invoke-direct {v0, v1, v2, v3}, Lo6/a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/a;->PDF417:Lo6/a;

    new-instance v0, Lo6/a;

    const-string v1, "AZTEC"

    const/16 v2, 0xe

    const/16 v3, 0x1000

    invoke-direct {v0, v1, v2, v3}, Lo6/a;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/a;->AZTEC:Lo6/a;

    invoke-static {}, Lo6/a;->g()[Lo6/a;

    move-result-object v0

    sput-object v0, Lo6/a;->$VALUES:[Lo6/a;

    invoke-static {v0}, Ls7/b;->a([Ljava/lang/Enum;)Ls7/a;

    move-result-object v0

    sput-object v0, Lo6/a;->$ENTRIES:Ls7/a;

    new-instance v0, Lo6/a$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lo6/a$a;-><init>(Lkotlin/jvm/internal/g;)V

    sput-object v0, Lo6/a;->Companion:Lo6/a$a;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Lo6/a;->intValue:I

    return-void
.end method

.method private static final synthetic g()[Lo6/a;
    .locals 3

    const/16 v0, 0xf

    new-array v0, v0, [Lo6/a;

    sget-object v1, Lo6/a;->UNKNOWN:Lo6/a;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lo6/a;->ALL_FORMATS:Lo6/a;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lo6/a;->CODE_128:Lo6/a;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Lo6/a;->CODE_39:Lo6/a;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Lo6/a;->CODE_93:Lo6/a;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    sget-object v1, Lo6/a;->CODABAR:Lo6/a;

    const/4 v2, 0x5

    aput-object v1, v0, v2

    sget-object v1, Lo6/a;->DATA_MATRIX:Lo6/a;

    const/4 v2, 0x6

    aput-object v1, v0, v2

    sget-object v1, Lo6/a;->EAN_13:Lo6/a;

    const/4 v2, 0x7

    aput-object v1, v0, v2

    sget-object v1, Lo6/a;->EAN_8:Lo6/a;

    const/16 v2, 0x8

    aput-object v1, v0, v2

    sget-object v1, Lo6/a;->ITF:Lo6/a;

    const/16 v2, 0x9

    aput-object v1, v0, v2

    sget-object v1, Lo6/a;->QR_CODE:Lo6/a;

    const/16 v2, 0xa

    aput-object v1, v0, v2

    sget-object v1, Lo6/a;->UPC_A:Lo6/a;

    const/16 v2, 0xb

    aput-object v1, v0, v2

    sget-object v1, Lo6/a;->UPC_E:Lo6/a;

    const/16 v2, 0xc

    aput-object v1, v0, v2

    sget-object v1, Lo6/a;->PDF417:Lo6/a;

    const/16 v2, 0xd

    aput-object v1, v0, v2

    sget-object v1, Lo6/a;->AZTEC:Lo6/a;

    const/16 v2, 0xe

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lo6/a;
    .locals 1

    const-class v0, Lo6/a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lo6/a;

    return-object p0
.end method

.method public static values()[Lo6/a;
    .locals 1

    sget-object v0, Lo6/a;->$VALUES:[Lo6/a;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lo6/a;

    return-object v0
.end method


# virtual methods
.method public final i()I
    .locals 1

    iget v0, p0, Lo6/a;->intValue:I

    return v0
.end method
