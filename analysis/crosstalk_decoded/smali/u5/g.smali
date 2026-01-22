.class public final synthetic Lu5/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc5/g;


# static fields
.field public static final synthetic a:Lu5/g;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lu5/g;

    invoke-direct {v0}, Lu5/g;-><init>()V

    sput-object v0, Lu5/g;->a:Lu5/g;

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

    const-class v0, Lx5/i;

    new-instance v1, Lv5/a;

    invoke-interface {p1, v0}, Lc5/d;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lx5/i;

    invoke-direct {v1, p1}, Lv5/a;-><init>(Lx5/i;)V

    return-object v1
.end method
