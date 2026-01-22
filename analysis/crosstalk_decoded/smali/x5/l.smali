.class public final enum Lx5/l;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lx5/l;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum BASE:Lx5/l;

.field public static final enum CUSTOM:Lx5/l;

.field public static final enum DIGITAL_INK:Lx5/l;

.field public static final enum DIGITAL_INK_SEGMENTATION:Lx5/l;

.field public static final enum ENTITY_EXTRACTION:Lx5/l;

.field public static final enum IMAGE_CAPTIONING:Lx5/l;

.field public static final enum TOXICITY_DETECTION:Lx5/l;

.field public static final enum TRANSLATE:Lx5/l;

.field public static final enum UNKNOWN:Lx5/l;

.field private static final synthetic zza:[Lx5/l;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    new-instance v0, Lx5/l;

    const-string v1, "UNKNOWN"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lx5/l;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lx5/l;->UNKNOWN:Lx5/l;

    new-instance v1, Lx5/l;

    const-string v3, "BASE"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lx5/l;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lx5/l;->BASE:Lx5/l;

    new-instance v3, Lx5/l;

    const-string v5, "TRANSLATE"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lx5/l;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lx5/l;->TRANSLATE:Lx5/l;

    new-instance v5, Lx5/l;

    const-string v7, "ENTITY_EXTRACTION"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Lx5/l;-><init>(Ljava/lang/String;I)V

    sput-object v5, Lx5/l;->ENTITY_EXTRACTION:Lx5/l;

    new-instance v7, Lx5/l;

    const-string v9, "CUSTOM"

    const/4 v10, 0x4

    invoke-direct {v7, v9, v10}, Lx5/l;-><init>(Ljava/lang/String;I)V

    sput-object v7, Lx5/l;->CUSTOM:Lx5/l;

    new-instance v9, Lx5/l;

    const-string v11, "DIGITAL_INK"

    const/4 v12, 0x5

    invoke-direct {v9, v11, v12}, Lx5/l;-><init>(Ljava/lang/String;I)V

    sput-object v9, Lx5/l;->DIGITAL_INK:Lx5/l;

    new-instance v11, Lx5/l;

    const-string v13, "DIGITAL_INK_SEGMENTATION"

    const/4 v14, 0x6

    invoke-direct {v11, v13, v14}, Lx5/l;-><init>(Ljava/lang/String;I)V

    sput-object v11, Lx5/l;->DIGITAL_INK_SEGMENTATION:Lx5/l;

    new-instance v13, Lx5/l;

    const-string v15, "TOXICITY_DETECTION"

    const/4 v14, 0x7

    invoke-direct {v13, v15, v14}, Lx5/l;-><init>(Ljava/lang/String;I)V

    sput-object v13, Lx5/l;->TOXICITY_DETECTION:Lx5/l;

    new-instance v15, Lx5/l;

    const-string v14, "IMAGE_CAPTIONING"

    const/16 v12, 0x8

    invoke-direct {v15, v14, v12}, Lx5/l;-><init>(Ljava/lang/String;I)V

    sput-object v15, Lx5/l;->IMAGE_CAPTIONING:Lx5/l;

    const/16 v14, 0x9

    new-array v14, v14, [Lx5/l;

    aput-object v0, v14, v2

    aput-object v1, v14, v4

    aput-object v3, v14, v6

    aput-object v5, v14, v8

    aput-object v7, v14, v10

    const/4 v0, 0x5

    aput-object v9, v14, v0

    const/4 v0, 0x6

    aput-object v11, v14, v0

    const/4 v0, 0x7

    aput-object v13, v14, v0

    aput-object v15, v14, v12

    sput-object v14, Lx5/l;->zza:[Lx5/l;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static values()[Lx5/l;
    .locals 1

    sget-object v0, Lx5/l;->zza:[Lx5/l;

    invoke-virtual {v0}, [Lx5/l;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lx5/l;

    return-object v0
.end method
