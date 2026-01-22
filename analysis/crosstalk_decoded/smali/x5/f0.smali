.class public final synthetic Lx5/f0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc5/g;


# static fields
.field public static final synthetic a:Lx5/f0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lx5/f0;

    invoke-direct {v0}, Lx5/f0;-><init>()V

    sput-object v0, Lx5/f0;->a:Lx5/f0;

    return-void
.end method

.method private synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lc5/d;)Ljava/lang/Object;
    .locals 2

    const-class v0, Landroid/content/Context;

    new-instance v1, Lx5/n;

    invoke-interface {p1, v0}, Lc5/d;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    invoke-direct {v1, p1}, Lx5/n;-><init>(Landroid/content/Context;)V

    return-object v1
.end method
