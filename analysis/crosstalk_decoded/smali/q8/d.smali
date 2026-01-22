.class public final enum Lq8/d;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lq8/d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lq8/d;

.field public static final enum ALREADY_SELECTED:Lq8/d;

.field public static final enum CANCELLED:Lq8/d;

.field public static final enum REREGISTER:Lq8/d;

.field public static final enum SUCCESSFUL:Lq8/d;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lq8/d;

    const-string v1, "SUCCESSFUL"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lq8/d;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lq8/d;->SUCCESSFUL:Lq8/d;

    new-instance v0, Lq8/d;

    const-string v1, "REREGISTER"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lq8/d;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lq8/d;->REREGISTER:Lq8/d;

    new-instance v0, Lq8/d;

    const-string v1, "CANCELLED"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lq8/d;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lq8/d;->CANCELLED:Lq8/d;

    new-instance v0, Lq8/d;

    const-string v1, "ALREADY_SELECTED"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lq8/d;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lq8/d;->ALREADY_SELECTED:Lq8/d;

    invoke-static {}, Lq8/d;->g()[Lq8/d;

    move-result-object v0

    sput-object v0, Lq8/d;->$VALUES:[Lq8/d;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method private static final synthetic g()[Lq8/d;
    .locals 3

    const/4 v0, 0x4

    new-array v0, v0, [Lq8/d;

    sget-object v1, Lq8/d;->SUCCESSFUL:Lq8/d;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lq8/d;->REREGISTER:Lq8/d;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lq8/d;->CANCELLED:Lq8/d;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Lq8/d;->ALREADY_SELECTED:Lq8/d;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lq8/d;
    .locals 1

    const-class v0, Lq8/d;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lq8/d;

    return-object p0
.end method

.method public static values()[Lq8/d;
    .locals 1

    sget-object v0, Lq8/d;->$VALUES:[Lq8/d;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lq8/d;

    return-object v0
.end method
