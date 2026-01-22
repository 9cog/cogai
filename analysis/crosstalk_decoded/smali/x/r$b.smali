.class public final enum Lx/r$b;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lx/r$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lx/r$b;

.field public static final enum CLOSED:Lx/r$b;

.field public static final enum CLOSING:Lx/r$b;

.field public static final enum OPEN:Lx/r$b;

.field public static final enum OPENING:Lx/r$b;

.field public static final enum PENDING_OPEN:Lx/r$b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lx/r$b;

    const-string v1, "PENDING_OPEN"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lx/r$b;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lx/r$b;->PENDING_OPEN:Lx/r$b;

    new-instance v0, Lx/r$b;

    const-string v1, "OPENING"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lx/r$b;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lx/r$b;->OPENING:Lx/r$b;

    new-instance v0, Lx/r$b;

    const-string v1, "OPEN"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lx/r$b;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lx/r$b;->OPEN:Lx/r$b;

    new-instance v0, Lx/r$b;

    const-string v1, "CLOSING"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lx/r$b;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lx/r$b;->CLOSING:Lx/r$b;

    new-instance v0, Lx/r$b;

    const-string v1, "CLOSED"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Lx/r$b;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lx/r$b;->CLOSED:Lx/r$b;

    invoke-static {}, Lx/r$b;->g()[Lx/r$b;

    move-result-object v0

    sput-object v0, Lx/r$b;->$VALUES:[Lx/r$b;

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

.method private static synthetic g()[Lx/r$b;
    .locals 3

    const/4 v0, 0x5

    new-array v0, v0, [Lx/r$b;

    sget-object v1, Lx/r$b;->PENDING_OPEN:Lx/r$b;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lx/r$b;->OPENING:Lx/r$b;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lx/r$b;->OPEN:Lx/r$b;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Lx/r$b;->CLOSING:Lx/r$b;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Lx/r$b;->CLOSED:Lx/r$b;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lx/r$b;
    .locals 1

    const-class v0, Lx/r$b;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lx/r$b;

    return-object p0
.end method

.method public static values()[Lx/r$b;
    .locals 1

    sget-object v0, Lx/r$b;->$VALUES:[Lx/r$b;

    invoke-virtual {v0}, [Lx/r$b;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lx/r$b;

    return-object v0
.end method
