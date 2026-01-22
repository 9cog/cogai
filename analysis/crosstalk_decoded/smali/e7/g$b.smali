.class final enum Le7/g$b;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le7/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401a
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Le7/g$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Le7/g$b;

.field public static final enum DETACHED:Le7/g$b;

.field public static final enum HIDDEN:Le7/g$b;

.field public static final enum INACTIVE:Le7/g$b;

.field public static final enum PAUSED:Le7/g$b;

.field public static final enum RESUMED:Le7/g$b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Le7/g$b;

    const-string v1, "DETACHED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Le7/g$b;-><init>(Ljava/lang/String;I)V

    sput-object v0, Le7/g$b;->DETACHED:Le7/g$b;

    new-instance v0, Le7/g$b;

    const-string v1, "RESUMED"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Le7/g$b;-><init>(Ljava/lang/String;I)V

    sput-object v0, Le7/g$b;->RESUMED:Le7/g$b;

    new-instance v0, Le7/g$b;

    const-string v1, "INACTIVE"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Le7/g$b;-><init>(Ljava/lang/String;I)V

    sput-object v0, Le7/g$b;->INACTIVE:Le7/g$b;

    new-instance v0, Le7/g$b;

    const-string v1, "HIDDEN"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Le7/g$b;-><init>(Ljava/lang/String;I)V

    sput-object v0, Le7/g$b;->HIDDEN:Le7/g$b;

    new-instance v0, Le7/g$b;

    const-string v1, "PAUSED"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Le7/g$b;-><init>(Ljava/lang/String;I)V

    sput-object v0, Le7/g$b;->PAUSED:Le7/g$b;

    invoke-static {}, Le7/g$b;->g()[Le7/g$b;

    move-result-object v0

    sput-object v0, Le7/g$b;->$VALUES:[Le7/g$b;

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

.method private static synthetic g()[Le7/g$b;
    .locals 3

    const/4 v0, 0x5

    new-array v0, v0, [Le7/g$b;

    sget-object v1, Le7/g$b;->DETACHED:Le7/g$b;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Le7/g$b;->RESUMED:Le7/g$b;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Le7/g$b;->INACTIVE:Le7/g$b;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Le7/g$b;->HIDDEN:Le7/g$b;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Le7/g$b;->PAUSED:Le7/g$b;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Le7/g$b;
    .locals 1

    const-class v0, Le7/g$b;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Le7/g$b;

    return-object p0
.end method

.method public static values()[Le7/g$b;
    .locals 1

    sget-object v0, Le7/g$b;->$VALUES:[Le7/g$b;

    invoke-virtual {v0}, [Le7/g$b;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Le7/g$b;

    return-object v0
.end method
