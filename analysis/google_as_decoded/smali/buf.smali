.class public final Lbuf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbrk;


# instance fields
.field private final a:Lfhq;


# direct methods
.method public constructor <init>(Ljava/util/Collection;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lfhq;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Lfhq;-><init>(Ljava/util/Collection;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lbuf;->a:Lfhq;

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


# virtual methods
.method public final synthetic a(Lbqq;Lbqj;Ldyt;)V
    .locals 2

    .line 1
    move-object p3, p2

    .line 2
    check-cast p3, Lbqx;

    .line 3
    .line 4
    iget-object v0, p3, Lbqx;->i:Lbqz;

    .line 5
    .line 6
    if-eqz v0, :cond_5

    .line 7
    .line 8
    iget-object v0, v0, Lbqz;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    invoke-interface {p1}, Lbqq;->a()Lbrc;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x0

    .line 22
    if-eqz p2, :cond_3

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object p2, p3, Lbqx;->e:Ljava/lang/String;

    .line 28
    .line 29
    if-nez p2, :cond_2

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-interface {v0}, Lbrc;->e()Lbra;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    invoke-interface {p3, p2}, Lbra;->c(Ljava/lang/String;)Lhdg;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    goto :goto_1

    .line 41
    :cond_3
    :goto_0
    move-object p2, v1

    .line 42
    :goto_1
    if-eqz p2, :cond_4

    .line 43
    .line 44
    iget-object p2, p2, Lhdg;->b:Lbrb;

    .line 45
    .line 46
    invoke-virtual {p2}, Lbrb;->B()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    :cond_4
    iget-object p0, p0, Lbuf;->a:Lfhq;

    .line 51
    .line 52
    const-string p2, "android.widget.EditText"

    .line 53
    .line 54
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    invoke-interface {p1}, Lbqq;->a()Lbrc;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    invoke-interface {p3}, Lbrc;->d()Lbqu;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    iget-object p3, p3, Lbqu;->b:Landroid/content/ComponentName;

    .line 67
    .line 68
    invoke-virtual {p0, p3}, Lfhq;->b(Landroid/content/ComponentName;)Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    if-ne p2, p0, :cond_5

    .line 73
    .line 74
    sget-object p0, Leqt;->a:Ldyt;

    .line 75
    .line 76
    sget-object p2, Ldyv;->a:Ldyv;

    .line 77
    .line 78
    invoke-interface {p1, p0, p2}, Lbqq;->d(Ldyt;Ldyw;)V

    .line 79
    .line 80
    .line 81
    :cond_5
    :goto_2
    return-void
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

.method public final b()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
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
.end method
