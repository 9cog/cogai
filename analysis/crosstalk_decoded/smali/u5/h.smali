.class public final synthetic Lu5/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc5/g;


# static fields
.field public static final synthetic a:Lu5/h;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lu5/h;

    invoke-direct {v0}, Lu5/h;-><init>()V

    sput-object v0, Lu5/h;->a:Lu5/h;

    return-void
.end method

.method private synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lc5/d;)Ljava/lang/Object;
    .locals 3

    new-instance v0, Lw5/c$a;

    const-class v1, Lv5/a;

    const-class v2, Lw5/a;

    invoke-interface {p1, v1}, Lc5/d;->b(Ljava/lang/Class;)Lj5/b;

    move-result-object p1

    invoke-direct {v0, v2, p1}, Lw5/c$a;-><init>(Ljava/lang/Class;Lj5/b;)V

    return-object v0
.end method
