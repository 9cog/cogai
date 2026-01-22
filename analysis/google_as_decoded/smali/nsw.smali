.class final Lnsw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lnig;

.field final synthetic b:Lngi;

.field final synthetic c:Lnsx;


# direct methods
.method public constructor <init>(Lnsx;Lnig;Lngi;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lnsw;->a:Lnig;

    .line 2
    .line 3
    iput-object p3, p0, Lnsw;->b:Lngi;

    .line 4
    .line 5
    iput-object p1, p0, Lnsw;->c:Lnsx;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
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
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lnsw;->c:Lnsx;

    .line 2
    .line 3
    iget-object v1, v0, Lnsx;->b:Lntg;

    .line 4
    .line 5
    iget-object v2, v1, Lntg;->s:Lnsx;

    .line 6
    .line 7
    if-ne v0, v2, :cond_1

    .line 8
    .line 9
    iget-boolean v0, v1, Lntg;->t:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lnsw;->a:Lnig;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lntg;->k(Lnig;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lnsw;->b:Lngi;

    .line 20
    .line 21
    sget-object v1, Lngi;->e:Lngi;

    .line 22
    .line 23
    if-eq v0, v1, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Lnsw;->c:Lnsx;

    .line 26
    .line 27
    iget-object v2, p0, Lnsw;->a:Lnig;

    .line 28
    .line 29
    filled-new-array {v0, v2}, [Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, v1, Lnsx;->b:Lntg;

    .line 34
    .line 35
    iget-object v1, v1, Lntg;->F:Lnfy;

    .line 36
    .line 37
    const/4 v2, 0x2

    .line 38
    const-string v3, "Entering {0} state with picker: {1}"

    .line 39
    .line 40
    invoke-virtual {v1, v2, v3, v0}, Lnfy;->b(ILjava/lang/String;[Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lnsw;->c:Lnsx;

    .line 44
    .line 45
    iget-object p0, p0, Lnsw;->b:Lngi;

    .line 46
    .line 47
    iget-object v0, v0, Lnsx;->b:Lntg;

    .line 48
    .line 49
    iget-object v0, v0, Lntg;->o:Lnpo;

    .line 50
    .line 51
    invoke-virtual {v0, p0}, Lnpo;->a(Lngi;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_0
    return-void
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
