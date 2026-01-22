.class public Lf9/f;
.super Lf9/j;
.source "SourceFile"


# static fields
.field private static final a:Lf9/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf9/p<",
            "Lh9/b;",
            ">;"
        }
    .end annotation
.end field

.field private static b:Lf9/f;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lf9/p;

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v1

    const-class v2, Lh9/b;

    const-string v3, "CreatedManager"

    const-string v4, "NotificationReceived"

    invoke-direct {v0, v1, v3, v2, v4}, Lf9/p;-><init>(Lk9/o;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)V

    sput-object v0, Lf9/f;->a:Lf9/p;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lf9/j;-><init>()V

    return-void
.end method

.method public static e()Lf9/f;
    .locals 1

    sget-object v0, Lf9/f;->b:Lf9/f;

    if-nez v0, :cond_0

    new-instance v0, Lf9/f;

    invoke-direct {v0}, Lf9/f;-><init>()V

    sput-object v0, Lf9/f;->b:Lf9/f;

    :cond_0
    sget-object v0, Lf9/f;->b:Lf9/f;

    return-object v0
.end method


# virtual methods
.method public d(Landroid/content/Context;)Z
    .locals 1

    sget-object v0, Lf9/f;->a:Lf9/p;

    invoke-virtual {v0, p1}, Lf9/p;->a(Landroid/content/Context;)Z

    move-result p1

    return p1
.end method

.method public f(Landroid/content/Context;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lh9/b;",
            ">;"
        }
    .end annotation

    sget-object v0, Lf9/f;->a:Lf9/p;

    const-string v1, "created"

    invoke-virtual {v0, p1, v1}, Lf9/p;->d(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public g(Landroid/content/Context;)Z
    .locals 2

    sget-object v0, Lf9/f;->a:Lf9/p;

    const-string v1, "created"

    invoke-virtual {v0, p1, v1}, Lf9/p;->g(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    return p1
.end method

.method public h(Landroid/content/Context;Ljava/lang/Integer;Ljava/util/Calendar;)Z
    .locals 1

    sget-object v0, Lf9/f;->a:Lf9/p;

    invoke-static {p2, p3}, Lf9/j;->c(Ljava/lang/Integer;Ljava/util/Calendar;)Ljava/lang/String;

    move-result-object p2

    const-string p3, "created"

    invoke-virtual {v0, p1, p3, p2}, Lf9/p;->f(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    return p1
.end method

.method public i(Landroid/content/Context;Lh9/b;)Z
    .locals 3

    sget-object v0, Lf9/f;->a:Lf9/p;

    iget-object v1, p2, Lg9/g;->k:Ljava/lang/Integer;

    iget-object v2, p2, Lg9/g;->b0:Ljava/util/Calendar;

    invoke-static {v1, v2}, Lf9/j;->c(Ljava/lang/Integer;Ljava/util/Calendar;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "created"

    invoke-virtual {v0, p1, v2, v1, p2}, Lf9/p;->h(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lg9/a;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    return p1
.end method
