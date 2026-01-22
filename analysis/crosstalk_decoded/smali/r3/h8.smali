.class public final Lr3/h8;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lr3/ma;

.field private final b:Lr3/e8;

.field private final c:Lr3/z7;


# direct methods
.method synthetic constructor <init>(Lr3/f8;Lr3/g8;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lr3/f8;->g(Lr3/f8;)Lr3/ma;

    move-result-object p2

    iput-object p2, p0, Lr3/h8;->a:Lr3/ma;

    invoke-static {p1}, Lr3/f8;->b(Lr3/f8;)Lr3/e8;

    move-result-object p2

    iput-object p2, p0, Lr3/h8;->b:Lr3/e8;

    invoke-static {p1}, Lr3/f8;->a(Lr3/f8;)Lr3/z7;

    move-result-object p1

    iput-object p1, p0, Lr3/h8;->c:Lr3/z7;

    return-void
.end method


# virtual methods
.method public final a()Lr3/z7;
    .locals 1
    .annotation build Lr3/j;
        zza = 0x32
    .end annotation

    iget-object v0, p0, Lr3/h8;->c:Lr3/z7;

    return-object v0
.end method

.method public final b()Lr3/e8;
    .locals 1
    .annotation build Lr3/j;
        zza = 0x2
    .end annotation

    iget-object v0, p0, Lr3/h8;->b:Lr3/e8;

    return-object v0
.end method

.method public final c()Lr3/ma;
    .locals 1
    .annotation build Lr3/j;
        zza = 0x1
    .end annotation

    iget-object v0, p0, Lr3/h8;->a:Lr3/ma;

    return-object v0
.end method
