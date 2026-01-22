.class public Lv8/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static c:Lv8/c;


# instance fields
.field protected final a:Lk9/o;

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ld9/c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>(Lk9/o;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lv8/c;->b:Ljava/util/List;

    iput-object p1, p0, Lv8/c;->a:Lk9/o;

    return-void
.end method

.method public static a()Lv8/c;
    .locals 2

    sget-object v0, Lv8/c;->c:Lv8/c;

    if-nez v0, :cond_0

    new-instance v0, Lv8/c;

    invoke-static {}, Lk9/o;->c()Lk9/o;

    move-result-object v1

    invoke-direct {v0, v1}, Lv8/c;-><init>(Lk9/o;)V

    sput-object v0, Lv8/c;->c:Lv8/c;

    :cond_0
    sget-object v0, Lv8/c;->c:Lv8/c;

    return-object v0
.end method


# virtual methods
.method public b(Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 1

    invoke-virtual {p2}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Le9/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p0, Lv8/c;->b:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    return-void

    :cond_0
    iget-object p1, p0, Lv8/c;->b:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld9/c;

    invoke-interface {v0, p2}, Ld9/c;->a(Ljava/lang/Exception;)V

    goto :goto_0

    :cond_1
    return-void
.end method
