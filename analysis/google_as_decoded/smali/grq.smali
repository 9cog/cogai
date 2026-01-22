.class public final enum Lgrq;
.super Ljava/lang/Enum;
.source "PG"


# static fields
.field public static final enum a:Lgrq;

.field public static final enum b:Lgrq;

.field public static final enum c:Lgrq;

.field public static final enum d:Lgrq;

.field private static final synthetic e:[Lgrq;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lgrq;

    .line 2
    .line 3
    const-string v1, "IS_ENABLED"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lgrq;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lgrq;->a:Lgrq;

    .line 10
    .line 11
    new-instance v1, Lgrq;

    .line 12
    .line 13
    const-string v2, "LANG_ADDED_FOR_AUTO_TRANSLATE"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Lgrq;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lgrq;->b:Lgrq;

    .line 20
    .line 21
    new-instance v2, Lgrq;

    .line 22
    .line 23
    const-string v3, "NEVER_TRANSLATE"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Lgrq;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lgrq;->c:Lgrq;

    .line 30
    .line 31
    new-instance v3, Lgrq;

    .line 32
    .line 33
    const-string v4, "LANG_DELETED"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Lgrq;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lgrq;->d:Lgrq;

    .line 40
    .line 41
    filled-new-array {v0, v1, v2, v3}, [Lgrq;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lgrq;->e:[Lgrq;

    .line 46
    .line 47
    return-void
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

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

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

.method public static values()[Lgrq;
    .locals 1

    .line 1
    sget-object v0, Lgrq;->e:[Lgrq;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lgrq;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lgrq;

    .line 8
    .line 9
    return-object v0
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
