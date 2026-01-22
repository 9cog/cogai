.class public final enum Lo6/b;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lo6/b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Ls7/a;

.field private static final synthetic $VALUES:[Lo6/b;

.field public static final enum NORMAL:Lo6/b;

.field public static final enum NO_DUPLICATES:Lo6/b;

.field public static final enum UNRESTRICTED:Lo6/b;


# instance fields
.field private final intValue:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lo6/b;

    const-string v1, "NO_DUPLICATES"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v2}, Lo6/b;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/b;->NO_DUPLICATES:Lo6/b;

    new-instance v0, Lo6/b;

    const-string v1, "NORMAL"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v2}, Lo6/b;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/b;->NORMAL:Lo6/b;

    new-instance v0, Lo6/b;

    const-string v1, "UNRESTRICTED"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2, v2}, Lo6/b;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lo6/b;->UNRESTRICTED:Lo6/b;

    invoke-static {}, Lo6/b;->g()[Lo6/b;

    move-result-object v0

    sput-object v0, Lo6/b;->$VALUES:[Lo6/b;

    invoke-static {v0}, Ls7/b;->a([Ljava/lang/Enum;)Ls7/a;

    move-result-object v0

    sput-object v0, Lo6/b;->$ENTRIES:Ls7/a;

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

    iput p3, p0, Lo6/b;->intValue:I

    return-void
.end method

.method private static final synthetic g()[Lo6/b;
    .locals 3

    const/4 v0, 0x3

    new-array v0, v0, [Lo6/b;

    sget-object v1, Lo6/b;->NO_DUPLICATES:Lo6/b;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lo6/b;->NORMAL:Lo6/b;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lo6/b;->UNRESTRICTED:Lo6/b;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lo6/b;
    .locals 1

    const-class v0, Lo6/b;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lo6/b;

    return-object p0
.end method

.method public static values()[Lo6/b;
    .locals 1

    sget-object v0, Lo6/b;->$VALUES:[Lo6/b;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lo6/b;

    return-object v0
.end method
