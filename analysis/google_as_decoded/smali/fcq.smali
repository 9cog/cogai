.class public final Lfcq;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Lfcr;

.field final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public constructor <init>(Lfcr;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Lfcq;->c:I

    .line 2
    .line 3
    iput-object p1, p0, Lfcq;->a:Lfcr;

    .line 4
    .line 5
    iput-object p2, p0, Lfcq;->b:Ljava/lang/Object;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Logp;-><init>(I)V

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
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lfcq;->c:I

    .line 2
    .line 3
    const-string v1, "_connection"

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eq v0, v2, :cond_0

    .line 9
    .line 10
    check-cast p1, Lbdx;

    .line 11
    .line 12
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lfcq;->b:Ljava/lang/Object;

    .line 16
    .line 17
    iget-object p0, p0, Lfcq;->a:Lfcr;

    .line 18
    .line 19
    iget-object p0, p0, Lfcr;->b:Lafr;

    .line 20
    .line 21
    invoke-virtual {p0, p1, v0}, Lafr;->c(Lbdx;Ljava/lang/Iterable;)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Locn;->a:Locn;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_0
    check-cast p1, Lbdx;

    .line 28
    .line 29
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lfcq;->b:Ljava/lang/Object;

    .line 33
    .line 34
    iget-object p0, p0, Lfcq;->a:Lfcr;

    .line 35
    .line 36
    iget-object p0, p0, Lfcr;->c:Lafp;

    .line 37
    .line 38
    invoke-virtual {p0, p1, v0}, Lafp;->c(Lbdx;Ljava/lang/Iterable;)V

    .line 39
    .line 40
    .line 41
    sget-object p0, Locn;->a:Locn;

    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_1
    check-cast p1, Lbdx;

    .line 45
    .line 46
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lfcq;->b:Ljava/lang/Object;

    .line 50
    .line 51
    iget-object p0, p0, Lfcq;->a:Lfcr;

    .line 52
    .line 53
    iget-object p0, p0, Lfcr;->b:Lafr;

    .line 54
    .line 55
    invoke-virtual {p0, p1, v0}, Lafr;->d(Lbdx;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    sget-object p0, Locn;->a:Locn;

    .line 59
    .line 60
    return-object p0
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
