.class final enum Lx/w$a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401a
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lx/w$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lx/w$a;

.field public static final enum INITIALIZED:Lx/w$a;

.field public static final enum INITIALIZING:Lx/w$a;

.field public static final enum INITIALIZING_ERROR:Lx/w$a;

.field public static final enum SHUTDOWN:Lx/w$a;

.field public static final enum UNINITIALIZED:Lx/w$a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lx/w$a;

    const-string v1, "UNINITIALIZED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lx/w$a;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lx/w$a;->UNINITIALIZED:Lx/w$a;

    new-instance v0, Lx/w$a;

    const-string v1, "INITIALIZING"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lx/w$a;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lx/w$a;->INITIALIZING:Lx/w$a;

    new-instance v0, Lx/w$a;

    const-string v1, "INITIALIZING_ERROR"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lx/w$a;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lx/w$a;->INITIALIZING_ERROR:Lx/w$a;

    new-instance v0, Lx/w$a;

    const-string v1, "INITIALIZED"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lx/w$a;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lx/w$a;->INITIALIZED:Lx/w$a;

    new-instance v0, Lx/w$a;

    const-string v1, "SHUTDOWN"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Lx/w$a;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lx/w$a;->SHUTDOWN:Lx/w$a;

    invoke-static {}, Lx/w$a;->g()[Lx/w$a;

    move-result-object v0

    sput-object v0, Lx/w$a;->$VALUES:[Lx/w$a;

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

.method private static synthetic g()[Lx/w$a;
    .locals 3

    const/4 v0, 0x5

    new-array v0, v0, [Lx/w$a;

    sget-object v1, Lx/w$a;->UNINITIALIZED:Lx/w$a;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lx/w$a;->INITIALIZING:Lx/w$a;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lx/w$a;->INITIALIZING_ERROR:Lx/w$a;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Lx/w$a;->INITIALIZED:Lx/w$a;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Lx/w$a;->SHUTDOWN:Lx/w$a;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lx/w$a;
    .locals 1

    const-class v0, Lx/w$a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lx/w$a;

    return-object p0
.end method

.method public static values()[Lx/w$a;
    .locals 1

    sget-object v0, Lx/w$a;->$VALUES:[Lx/w$a;

    invoke-virtual {v0}, [Lx/w$a;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lx/w$a;

    return-object v0
.end method
