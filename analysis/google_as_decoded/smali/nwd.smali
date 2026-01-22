.class final Lnwd;
.super Lnqz;
.source "PG"


# static fields
.field static final b:Lnfr;


# instance fields
.field public final c:Lnwa;

.field public final d:Lnkl;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lnfr;

    .line 2
    .line 3
    const-string v1, "io.grpc.internal.RetryingNameResolver.RESOLUTION_RESULT_LISTENER_KEY"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lnfr;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lnwd;->b:Lnfr;

    .line 9
    .line 10
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Lnjj;Lnwa;Lnkl;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lnqz;-><init>(Lnjj;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lnwd;->c:Lnwa;

    .line 5
    .line 6
    iput-object p3, p0, Lnwd;->d:Lnkl;

    .line 7
    .line 8
    return-void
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method


# virtual methods
.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lnqz;->a:Lnjj;

    .line 2
    .line 3
    invoke-virtual {v0}, Lnjj;->b()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lnwd;->c:Lnwa;

    .line 7
    .line 8
    invoke-interface {p0}, Lnwa;->a()V

    .line 9
    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final c(Lnjg;)V
    .locals 1

    .line 1
    new-instance v0, Lnwc;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lnwc;-><init>(Lnwd;Lnjg;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lnqz;->a:Lnjj;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lnjj;->c(Lnjg;)V

    .line 9
    .line 10
    .line 11
    return-void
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
