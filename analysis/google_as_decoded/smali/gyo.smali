.class public final Lgyo;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ldyw;


# static fields
.field public static final a:Ldyt;

.field public static final b:Ldyt;

.field public static final c:Ldyt;

.field public static final d:Ldyt;

.field public static final e:Ldyt;


# instance fields
.field public final f:Lgyn;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ldyu;

    .line 2
    .line 3
    const-string v1, "message_state"

    .line 4
    .line 5
    const-class v2, Lgyo;

    .line 6
    .line 7
    invoke-direct {v0, v2, v1}, Ldyu;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lgyo;->a:Ldyt;

    .line 11
    .line 12
    new-instance v0, Ldyu;

    .line 13
    .line 14
    const-string v1, "running_message_state"

    .line 15
    .line 16
    invoke-direct {v0, v2, v1}, Ldyu;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lgyo;->b:Ldyt;

    .line 20
    .line 21
    new-instance v0, Ldyu;

    .line 22
    .line 23
    const-string v1, "latest_message_state"

    .line 24
    .line 25
    invoke-direct {v0, v2, v1}, Ldyu;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    sput-object v0, Lgyo;->c:Ldyt;

    .line 29
    .line 30
    new-instance v0, Ldyu;

    .line 31
    .line 32
    const-string v1, "zero_state"

    .line 33
    .line 34
    invoke-direct {v0, v2, v1}, Ldyu;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    sput-object v0, Lgyo;->d:Ldyt;

    .line 38
    .line 39
    new-instance v0, Ldyu;

    .line 40
    .line 41
    const-string v1, "all_message_state"

    .line 42
    .line 43
    invoke-direct {v0, v2, v1}, Ldyu;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sput-object v0, Lgyo;->e:Ldyt;

    .line 47
    .line 48
    return-void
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

.method public constructor <init>(Lgyn;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgyo;->f:Lgyn;

    .line 5
    .line 6
    return-void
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
.end method

.method public static a(Lbqq;)Lgyo;
    .locals 2

    .line 1
    invoke-interface {p0}, Lbqq;->a()Lbrc;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lgyo;->c:Ldyt;

    .line 6
    .line 7
    invoke-interface {p0, v0, v1}, Lbqq;->c(Lbrc;Ldyt;)Ldyw;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lgyo;

    .line 12
    .line 13
    return-object p0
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
.end method

.method public static b(Lbqq;)Lgyo;
    .locals 2

    .line 1
    invoke-interface {p0}, Lbqq;->a()Lbrc;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lgyo;->a:Ldyt;

    .line 6
    .line 7
    invoke-interface {p0, v0, v1}, Lbqq;->c(Lbrc;Ldyt;)Ldyw;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lgyo;

    .line 12
    .line 13
    return-object p0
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
.end method

.method public static c(Lbqq;)Lgyo;
    .locals 2

    .line 1
    invoke-interface {p0}, Lbqq;->a()Lbrc;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lgyo;->d:Ldyt;

    .line 6
    .line 7
    invoke-interface {p0, v0, v1}, Lbqq;->c(Lbrc;Ldyt;)Ldyw;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lgyo;

    .line 12
    .line 13
    return-object p0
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
.end method
