.class final Lcsu;
.super Liwc;
.source "PG"


# instance fields
.field final synthetic a:Lcrj;

.field final synthetic b:Lcsz;


# direct methods
.method public constructor <init>(Lcsz;Lcrj;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcsu;->a:Lcrj;

    .line 2
    .line 3
    iput-object p1, p0, Lcsu;->b:Lcsz;

    .line 4
    .line 5
    invoke-direct {p0}, Liwc;-><init>()V

    .line 6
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
.end method


# virtual methods
.method public final b(Ljava/lang/String;)V
    .locals 1

    .line 1
    sget v0, Lctc;->b:I

    .line 2
    .line 3
    const-string v0, "captions_i18n_v0"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcsu;->b:Lcsz;

    .line 12
    .line 13
    iget-object p0, p0, Lcsu;->a:Lcrj;

    .line 14
    .line 15
    invoke-virtual {p1, p0}, Lcsz;->m(Lcrj;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
