.class public Lb9/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static a:Lb9/b;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private a(Ljava/lang/String;Lb9/a;)Lb9/a;
    .locals 1

    invoke-static {}, Lv8/c;->a()Lv8/c;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lv8/c;->b(Ljava/lang/String;Ljava/lang/Exception;)V

    return-object p2
.end method

.method public static e()Lb9/b;
    .locals 1

    sget-object v0, Lb9/b;->a:Lb9/b;

    if-nez v0, :cond_0

    new-instance v0, Lb9/b;

    invoke-direct {v0}, Lb9/b;-><init>()V

    sput-object v0, Lb9/b;->a:Lb9/b;

    :cond_0
    sget-object v0, Lb9/b;->a:Lb9/b;

    return-object v0
.end method

.method private f(Ljava/lang/String;Lb9/a;)V
    .locals 1

    invoke-static {}, Lv8/c;->a()Lv8/c;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lv8/c;->b(Ljava/lang/String;Ljava/lang/Exception;)V

    return-void
.end method


# virtual methods
.method public b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lb9/a;
    .locals 4

    new-instance v0, Lb9/a;

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {p4}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    aput-object v2, v1, v3

    const-string v2, "%s"

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p2, v1, p3, p4}, Lb9/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    invoke-direct {p0, p1, v0}, Lb9/b;->a(Ljava/lang/String;Lb9/a;)Lb9/a;

    move-result-object p1

    return-object p1
.end method

.method public c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lb9/a;
    .locals 1

    new-instance v0, Lb9/a;

    invoke-direct {v0, p2, p3, p4}, Lb9/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lb9/b;->a(Ljava/lang/String;Lb9/a;)Lb9/a;

    move-result-object p1

    return-object p1
.end method

.method public d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lb9/a;
    .locals 1

    new-instance v0, Lb9/a;

    invoke-direct {v0, p2, p3, p4, p5}, Lb9/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    invoke-direct {p0, p1, v0}, Lb9/b;->a(Ljava/lang/String;Lb9/a;)Lb9/a;

    move-result-object p1

    return-object p1
.end method

.method public g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 4

    new-instance v0, Lb9/a;

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {p4}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    aput-object v2, v1, v3

    const-string v2, "%s"

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p2, v1, p3, p4}, Lb9/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    invoke-direct {p0, p1, v0}, Lb9/b;->f(Ljava/lang/String;Lb9/a;)V

    return-void
.end method

.method public h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    new-instance v0, Lb9/a;

    invoke-direct {v0, p2, p3, p4}, Lb9/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {p0, p1, v0}, Lb9/b;->f(Ljava/lang/String;Lb9/a;)V

    return-void
.end method

.method public i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 1

    new-instance v0, Lb9/a;

    invoke-direct {v0, p2, p3, p4, p5}, Lb9/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    invoke-direct {p0, p1, v0}, Lb9/b;->f(Ljava/lang/String;Lb9/a;)V

    return-void
.end method
