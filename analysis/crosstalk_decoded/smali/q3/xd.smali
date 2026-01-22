.class public final Lq3/xd;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lq3/dd;


# direct methods
.method synthetic constructor <init>(Lq3/vd;Lq3/wd;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lq3/vd;->a(Lq3/vd;)Lq3/dd;

    move-result-object p1

    iput-object p1, p0, Lq3/xd;->a:Lq3/dd;

    return-void
.end method


# virtual methods
.method public final a()Lq3/dd;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x1
    .end annotation

    iget-object v0, p0, Lq3/xd;->a:Lq3/dd;

    return-object v0
.end method
