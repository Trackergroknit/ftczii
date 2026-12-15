// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.exchange.wallet.network;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssetNetworkRepository extends JpaRepository<AssetNetwork, Long> {

    List<AssetNetwork> findByAssetId(Long assetId);

    Optional<AssetNetwork> findByAssetIdAndNetworkId(Long assetId, Long networkId);

    List<AssetNetwork> findByAssetIdAndWithdrawalEnabledTrue(Long assetId);
}
