.class final Lq3/ca;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le5/d;


# static fields
.field static final a:Lq3/ca;

.field private static final b:Le5/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lq3/ca;

    invoke-direct {v0}, Lq3/ca;-><init>()V

    sput-object v0, Lq3/ca;->a:Lq3/ca;

    const-string v0, "errorCode"

    invoke-static {v0}, Le5/c;->a(Ljava/lang/String;)Le5/c$b;

    move-result-object v0

    new-instance v1, Lq3/n2;

    invoke-direct {v1}, Lq3/n2;-><init>()V

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Lq3/n2;->a(I)Lq3/n2;

    invoke-virtual {v1}, Lq3/n2;->b()Lq3/r2;

    move-result-object v1

    invoke-virtual {v0, v1}, Le5/c$b;->b(Ljava/lang/annotation/Annotation;)Le5/c$b;

    move-result-object v0

    invoke-virtual {v0}, Le5/c$b;->a()Le5/c;

    move-result-object v0

    sput-object v0, Lq3/ca;->b:Le5/c;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lq3/rf;

    check-cast p2, Le5/e;

    const/4 p1, 0x0

    throw p1
.end method
